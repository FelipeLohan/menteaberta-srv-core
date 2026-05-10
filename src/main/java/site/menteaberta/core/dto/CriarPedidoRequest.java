package site.menteaberta.core.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CriarPedidoRequest(
        @NotBlank @Size(max = 255) String titulo,
        @NotBlank String descricao,
        @NotNull @Valid ContatoDto contato
) {}
