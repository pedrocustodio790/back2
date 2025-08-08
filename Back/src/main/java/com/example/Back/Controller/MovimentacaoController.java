package com.example.Back.Controller;
import com.example.Back.DTO.MovimentacaoRequest;
import com.example.Back.DTO.MovimentacaoResponse;
import com.example.Back.Entity.Componente;
import com.example.Back.Entity.Movimentacao;
import com.example.Back.Entity.Usuario;
import com.example.Back.Service.MovimentacaoService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/movimentacoes")
@RequiredArgsConstructor
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<MovimentacaoResponse> registrarMovimentacao(
            @RequestBody MovimentacaoRequest request, Authentication authentication) throws BadRequestException {
        Movimentacao movimentacao = new Movimentacao();
        movimentacao.setComponente(new Componente() {{ setId(request.getComponenteId()); }});
        movimentacao.setTipo(Movimentacao.TipoMovimentacao.valueOf(request.getTipo().toUpperCase()));
        movimentacao.setQuantidade(request.getQuantidade());
        movimentacao.setObservacao(request.getObservacao());
        Movimentacao saved = movimentacaoService.registrarMovimentacao(
                movimentacao, getUsuarioId(authentication), getClientIp());
        return ResponseEntity.ok(toResponse(saved));
    }

    @GetMapping("/recentes")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<MovimentacaoResponse>> listarMovimentacoesRecentes() {
        List<MovimentacaoResponse> response = movimentacaoService.listarMovimentacoesRecentes()
                .stream().map(this::toResponse).collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    private MovimentacaoResponse toResponse(Movimentacao movimentacao) {
        MovimentacaoResponse response = new MovimentacaoResponse();
        response.setId(movimentacao.getId());
        response.setComponenteNome(movimentacao.getComponente().getNome());
        response.setTipo(movimentacao.getTipo().toString());
        response.setQuantidade(movimentacao.getQuantidade());
        response.setUsuarioNome(movimentacao.getUsuario().getNomeCompleto());
        response.setDataMovimentacao(movimentacao.getDataMovimentacao());
        response.setObservacao(movimentacao.getObservacao());
        return response;
    }

    private Long getUsuarioId(Authentication authentication) {
        return ((Usuario) authentication.getPrincipal()).getId();
    }

    private String getClientIp() {
        // Implementar lógica para obter IP do cliente (exemplo simplificado)
        return "127.0.0.1";
    }
}