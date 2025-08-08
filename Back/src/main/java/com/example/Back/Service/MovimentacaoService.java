package com.example.Back.Service;

import com.example.Back.Entity.Componente;
import com.example.Back.Entity.Movimentacao;
import com.example.Back.Entity.Usuario;
import com.example.Back.Exception.ResourceNotFoundException;
import com.example.Back.Repository.ComponenteRepository;
import com.example.Back.Repository.MovimentacaoRepository;
import com.example.Back.Repository.UsuarioRepository; // Import adicionado
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final ComponenteRepository componenteRepository;
    private final UsuarioRepository usuarioRepository; // Dependência adicionada

    @Transactional
    public Movimentacao registrarMovimentacao(Movimentacao movimentacao, Long usuarioId, String ipOrigem) throws BadRequestException {
        Componente componente = componenteRepository.findById(movimentacao.getComponente().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Componente não encontrado."));

        if (movimentacao.getTipo() == Movimentacao.TipoMovimentacao.SAIDA &&
                movimentacao.getQuantidade() > componente.getQuantidade()) {
            throw new BadRequestException("Quantidade em estoque insuficiente.");
        }

        if (movimentacao.getTipo() == Movimentacao.TipoMovimentacao.ENTRADA) {
            componente.setQuantidade(componente.getQuantidade() + movimentacao.getQuantidade());
        } else {
            componente.setQuantidade(Math.max(0, componente.getQuantidade() - movimentacao.getQuantidade()));
        }

        // Busca o usuário completo para garantir que ele existe
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário da movimentação não encontrado."));

        movimentacao.setComponente(componente);
        // Associa a entidade Usuario completa e válida
        movimentacao.setUsuario(usuario);
        movimentacao.setIpOrigem(ipOrigem);

        componenteRepository.save(componente);
        return movimentacaoRepository.save(movimentacao);
    }

    @Transactional(readOnly = true)
    public List<Movimentacao> listarMovimentacoesRecentes() {
        return movimentacaoRepository.findTop10ByOrderByDataMovimentacaoDesc();
    }
}