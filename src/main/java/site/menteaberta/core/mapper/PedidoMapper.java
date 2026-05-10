package site.menteaberta.core.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import site.menteaberta.core.dto.ContatoDto;
import site.menteaberta.core.dto.CriarPedidoRequest;
import site.menteaberta.core.dto.PedidoResponse;
import site.menteaberta.core.model.ContatoPaciente;
import site.menteaberta.core.model.Pedido;

@Mapper(componentModel = "spring")
public interface PedidoMapper {

    @Mapping(target = "id",         ignore = true)
    @Mapping(target = "pacienteId", ignore = true)
    @Mapping(target = "status",     ignore = true)
    @Mapping(target = "criadoEm",   ignore = true)
    Pedido toEntity(CriarPedidoRequest request);

    PedidoResponse toResponse(Pedido pedido);

    ContatoPaciente toEmbeddable(ContatoDto dto);

    ContatoDto toDto(ContatoPaciente embeddable);
}
