package com.example.demo.controllers;

import com.example.demo.entity.Usuario;
import com.example.demo.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    // LISTAR TODOS (GET)
    @RequestMapping(method = RequestMethod.GET)
    public List<Usuario> listarUsuarios() {
        return service.listarTodos();
    }

    // OBTENER POR ID (GET)
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Usuario obtenerUsuario(@PathVariable Integer id) {
        return service.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    // CREAR USUARIO (POST)
    @RequestMapping(method = RequestMethod.POST)
    public Usuario crearUsuario(@RequestParam  String nombre) {
        return service.crearUsuario(nombre);
    }

    // ACTUALIZAR USUARIO (PUT)
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public Usuario actualizarUsuario(@PathVariable Integer id, @RequestBody Usuario usuario) {
        return service.actualizarUsuario(id, usuario);
    }

    // ELIMINAR USUARIO (DELETE)
    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void eliminarUsuario(@PathVariable Integer id) {
        service.eliminarUsuario(id);
    }
}