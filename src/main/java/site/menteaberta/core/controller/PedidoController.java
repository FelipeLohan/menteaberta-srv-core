package site.menteaberta.core.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import site.menteaberta.core.dto.CriarPedidoRequest;
import site.menteaberta.core.dto.PedidoResponse;
import site.menteaberta.core.service.PedidoService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAuthority('ROLE_PACIENTE')")
    public PedidoResponse criar(@Valid @RequestBody CriarPedidoRequest request,
                                @AuthenticationPrincipal String email) {
        return service.criar(request, email);
    }

    @GetMapping("/meus")
    @PreAuthorize("hasAuthority('ROLE_PACIENTE')")
    public List<PedidoResponse> listarMeus(@AuthenticationPrincipal String email) {
        return service.listarMeus(email);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_PSICOLOGO')")
    public List<PedidoResponse> listarTodos() {
        return service.listarTodos();
    }

    @PatchMapping("/{id}/encerrar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAuthority('ROLE_PACIENTE')")
    public void encerrar(@PathVariable UUID id,
                         @AuthenticationPrincipal String email) {
        service.encerrar(id, email);
    }
}
