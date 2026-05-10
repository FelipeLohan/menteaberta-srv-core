package site.menteaberta.core.dto;

import site.menteaberta.core.model.StatusPedido;

import java.time.OffsetDateTime;
import java.util.UUID;

public record PedidoResponse(
        UUID id,
        String pacienteId,
        String titulo,
        String descricao,
        ContatoDto contato,
        StatusPedido status,
        OffsetDateTime criadoEm
) {}
