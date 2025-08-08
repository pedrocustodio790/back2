package com.example.Back.Controller;

import com.example.Back.DTO.ComponenteRequest;
import com.example.Back.DTO.ComponenteResponse;
import com.example.Back.Entity.Categoria;
import com.example.Back.Entity.Componente;
import com.example.Back.Entity.Localizacao;
import com.example.Back.Entity.Usuario;
import com.example.Back.Service.ComponenteService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/componentes")
@RequiredArgsConstructor
public class ComponenteController {

    private final ComponenteService componenteService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ComponenteResponse> criarComponente(
            @RequestBody ComponenteRequest request, Authentication authentication) throws BadRequestException {
        Componente componente = new Componente();
        componente.setNome(request.getNome());
        componente.setCodigoPatrimonio(request.getCodigoPatrimonio());
        componente.setQuantidade(request.getQuantidade());
        componente.setLocalizacao(new Localizacao() {{ setId(request.getLocalizacaoId()); }});
        componente.setCategoria(new Categoria() {{ setId(request.getCategoriaId()); }});
        componente.setObservacoes(request.getObservacoes());
        Componente saved = componenteService. salvarComponente(componente, getUsuarioId(authentication));
        return ResponseEntity.ok(toResponse(saved));
    }

    @GetMapping("/baixo-estoque")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<ComponenteResponse>> listarBaixoEstoque() {
        List<ComponenteResponse> response = componenteService.listarComponentesBaixoEstoque()
                .stream().map(this::toResponse).collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Page<ComponenteResponse>> listarTodos(Pageable pageable) {
        Page<ComponenteResponse> response = componenteService.listarTodosComponentes(pageable)
                .map(this::toResponse);
        return ResponseEntity.ok(response);
    }

    private ComponenteResponse toResponse(Componente componente) {
        ComponenteResponse response = new ComponenteResponse();
        response.setId(componente.getId());
        response.setNome(componente.getNome());
        response.setCodigoPatrimonio(componente.getCodigoPatrimonio());
        response.setQuantidade(componente.getQuantidade());
        response.setLocalizacaoNome(componente.getLocalizacao().getNome());
        response.setCategoriaNome(componente.getCategoria().getNome());
        response.setObservacoes(componente.getObservacoes());
        response.setDataCadastro(componente.getDataCadastro());
        return response;
    }

    private Long getUsuarioId(Authentication authentication) {
        return ((Usuario) authentication.getPrincipal()).getId();
    }
}