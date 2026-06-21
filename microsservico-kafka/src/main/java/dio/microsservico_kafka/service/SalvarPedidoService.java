package dio.microsservico_kafka.service;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import dio.microsservico_kafka.data.PedidoData;
import dio.microsservico_kafka.model.PedidoEntity;
import dio.microsservico_kafka.repository.PedidosRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class SalvarPedidoService {
    private final KafkaTemplate<Object, Object> template;
    private final PedidosRepository repository;


    @KafkaListener(topics = "SalvarPedido", groupId = "MicrosservicoSalvaPedido")
    private void executar(ConsumerRecord<String, String> record) {
        log.info("Key = {}", record.key());
        log.info("Cabecalho = {}", record.headers());
        log.info("Particao = {}", record.partition());

        String strDados = record.value();

        ObjectMapper mapper = new ObjectMapper();
        PedidoData pedido = null;

        try {
            pedido = mapper.readValue(strDados, PedidoData.class);
            gravar(pedido);

            template.send("PedidoSalvo", "Pedido processado: " + pedido.getCodigo());
            log.info("Pedido salvo e confirmação enviada para o tópico PedidoSalvo");

        } catch (JsonProcessingException ex) {
            log.error("Falha na conversão do evento | [dados={}]", strDados, ex);
            return;
        }

        log.info("Evento Recebido = {}", pedido);
    }

    private void gravar(PedidoData pedido) {
        PedidoEntity entity = new PedidoEntity(pedido.getCodigo(), pedido.getNomeProduto(), pedido.getValor());
        repository.save(entity);
    }
}