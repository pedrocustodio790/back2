package com.example.Back.Service;

import com.example.Back.Config.JwtTokenProvider;
import com.example.Back.Entity.Usuario;
import com.example.Back.Repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public String registrar(Usuario usuario) throws BadRequestException {
        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            throw new BadRequestException("E-mail já registrado.");
        }
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        usuarioRepository.save(usuario);
        return jwtTokenProvider.generateToken(usuario);
    }

    @Transactional
    public String login(String email, String senha) throws BadRequestException {
        // Esta linha valida o usuário e, se for sucesso, o carrega no contexto de segurança
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, senha));

        // Obtém o usuário autenticado do contexto, evitando uma nova busca no banco
        Usuario usuario = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        // Atualiza e salva a data do último login
        usuario.setUltimoLogin(LocalDateTime.now());
        usuarioRepository.save(usuario);

        return jwtTokenProvider.generateToken(usuario);
    }
}