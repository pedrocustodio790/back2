package com.example.Back.Service;

import com.example.Back.Entity.Categoria;
import com.example.Back.Entity.Componente;
import com.example.Back.Entity.Localizacao;
import com.example.Back.Entity.Usuario;
import com.example.Back.Exception.ResourceNotFoundException;
import com.example.Back.Repository.CategoriaRepository;
import com.example.Back.Repository.ComponenteRepository;
import com.example.Back.Repository.LocalizacaoRepository;
import com.example.Back.Repository.UsuarioRepository; // Import adicionado
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComponenteService {

    private final ComponenteRepository componenteRepository;
    private final LocalizacaoRepository localizacaoRepository;
    private final CategoriaRepository categoriaRepository;
    private final UsuarioRepository usuarioRepository; // Dependência adicionada

    @Transactional
    public Componente salvarComponente(Componente componente, Long usuarioId) throws BadRequestException {
        if (componenteRepository.findByCodigoPatrimonio(componente.getCodigoPatrimonio()).isPresent()) {
            throw new BadRequestException("Código de patrimônio já existe.");
        }

        // Busca as entidades relacionadas
        Localizacao localizacao = localizacaoRepository.findById(componente.getLocalizacao().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Localização não encontrada."));
        Categoria categoria = categoriaRepository.findById(componente.getCategoria().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada."));
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário responsável não encontrado."));

        componente.setLocalizacao(localizacao);
        componente.setCategoria(categoria);

        // Associa a entidade Usuario completa e válida, garantindo integridade
        componente.setUsuario(usuario);

        return componenteRepository.save(componente);
    }

    // Os métodos de listagem continuam iguais
    @Transactional(readOnly = true)
    public Page<Componente> listarTodosComponentes(Pageable pageable) {
        return componenteRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public List<Componente> listarComponentesBaixoEstoque() {
        return componenteRepository.findByQuantidadeLessThan(10);
    }

    @Transactional(readOnly = true)
    public List<Componente> listarPorLocalizacao(Integer localizacaoId) {
        return componenteRepository.findByLocalizacaoId(localizacaoId);
    }

    @Transactional(readOnly = true)
    public List<Componente> listarPorCategoria(Integer categoriaId) {
        return componenteRepository.findByCategoriaId(categoriaId);
    }
}