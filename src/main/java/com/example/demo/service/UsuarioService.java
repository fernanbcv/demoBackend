package com.example.demo.service;

import com.example.demo.entity.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<Usuario> listarTodos();

    Optional<Usuario> obtenerPorId(Integer id);

    Usuario crearUsuario(String nombre);

    Usuario actualizarUsuario(Integer id, Usuario usuario);

    void eliminarUsuario(Integer id);
}
