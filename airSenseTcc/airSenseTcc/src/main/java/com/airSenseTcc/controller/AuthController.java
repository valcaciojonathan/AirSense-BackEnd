package com.airSenseTcc.controller;

import com.airSenseTcc.model.Usuario;
import com.airSenseTcc.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private UsuarioRepository repo;

    // =========================
    // LOGIN
    // =========================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario user) {

        System.out.println("CHEGOU NO LOGIN");

        Usuario u = repo.findByEmail(user.getEmail())
                .orElse(null);

        if (u == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Usuário não encontrado");
        }

        if (!u.getSenha().equals(user.getSenha())) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Senha inválida");
        }

        return ResponseEntity.ok("Login OK");
    }

    // =========================
    // REGISTER (CADASTRO)
    // =========================
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Usuario user) {

        System.out.println("CHEGOU NO REGISTER");
        System.out.println("Email: " + user.getEmail());

        // verifica se já existe
        if (repo.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Email já cadastrado");
        }

        Usuario novo = repo.save(user);

        return ResponseEntity.ok("Usuário criado com sucesso");
    }
}