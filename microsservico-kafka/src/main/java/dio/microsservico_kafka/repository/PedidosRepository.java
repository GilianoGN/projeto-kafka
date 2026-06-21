package dio.microsservico_kafka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dio.microsservico_kafka.model.PedidoEntity;

@Repository
public interface PedidosRepository extends JpaRepository<PedidoEntity, Long> {
}