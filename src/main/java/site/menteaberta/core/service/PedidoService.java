package site.menteaberta.core.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import site.menteaberta.core.dto.CriarPedidoRequest;
import site.menteaberta.core.dto.PedidoResponse;
import site.menteaberta.core.mapper.PedidoMapper;
import site.menteaberta.core.model.Pedido;
import site.menteaberta.core.model.StatusPedido;
import site.menteaberta.core.repository.PedidoRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository repository;
    private final PedidoMapper mapper;

    @Transactional
    public PedidoResponse criar(CriarPedidoRequest request, String pacienteId) {
        Pedido pedido = mapper.toEntity(request);
        pedido.setPacienteId(pacienteId);
        return mapper.toResponse(repository.save(pedido));
    }

    public List<PedidoResponse> listarMeus(String pacienteId) {
        return repository.findByPacienteIdOrderByCriadoEmDesc(pacienteId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public List<PedidoResponse> listarTodos() {
        return repository.findByStatusOrderByCriadoEmDesc(StatusPedido.ABERTO)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional
    public void encerrar(UUID id, String pacienteId) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado"));

        if (!pedido.getPacienteId().equals(pacienteId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Acesso negado");
        }

        pedido.setStatus(StatusPedido.ENCERRADO);
    }
}
