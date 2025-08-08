package com.example.Back.Controller;
import com.example.Back.DTO.AuthResponse;
import com.example.Back.DTO.LoginRequest;
import com.example.Back.DTO.RegistroRequest;
import com.example.Back.Entity.Usuario;
import com.example.Back.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/registrar")
    public ResponseEntity<AuthResponse> registrar(@RequestBody RegistroRequest request) throws BadRequestException {
        Usuario usuario = new Usuario();
        usuario.setNomeCompleto(request.getNomeCompleto());
        usuario.setEmail(request.getEmail());
        usuario.setSenha(request.getSenha());
        String token = authService.registrar(usuario);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) throws BadRequestException {
        String token = authService.login(request.getEmail(), request.getSenha());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}