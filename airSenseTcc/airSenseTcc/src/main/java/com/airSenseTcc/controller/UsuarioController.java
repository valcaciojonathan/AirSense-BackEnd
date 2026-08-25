package com.airSenseTcc.controller;

import com.airSenseTcc.model.Usuario;
import com.airSenseTcc.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repo;

    // ✅ SALVAR (cadastro)
    @PostMapping
    public Usuario salvar(@RequestBody Usuario usuario) {
        return repo.save(usuario);
    }

    // ✅ LISTAR
    @GetMapping
    public List<Usuario> listar() {
        return repo.findAll();
    }

    // ✅ BUSCAR POR ID
    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }

    // ✅ ATUALIZAR
    @PutMapping("/{id}")
    public Usuario atualizar(@PathVariable Long id, @RequestBody Usuario usuario) {

        Usuario existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        existente.setNome(usuario.getNome());
        existente.setEmail(usuario.getEmail());
        existente.setSenha(usuario.getSenha());

        return repo.save(existente);
    }

    // ✅ EXCLUIR
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        repo.deleteById(id);
    }
}