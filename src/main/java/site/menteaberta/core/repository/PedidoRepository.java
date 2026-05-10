package site.menteaberta.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import site.menteaberta.core.model.Pedido;
import site.menteaberta.core.model.StatusPedido;

import java.util.List;
import java.util.UUID;

public interface PedidoRepository extends JpaRepository<Pedido, UUID> {
    List<Pedido> findByPacienteIdOrderByCriadoEmDesc(String pacienteId);
    List<Pedido> findByStatusOrderByCriadoEmDesc(StatusPedido status);
}
