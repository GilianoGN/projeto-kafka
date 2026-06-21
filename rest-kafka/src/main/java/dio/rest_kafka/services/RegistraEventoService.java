package dio.rest_kafka.services;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegistraEventoService {
    
    private final KafkaTemplate<Object, Object> template;

    public <T> void adicionarEvento(@NonNull String topico, T dados) {
        template.send(topico, dados);
    }
}