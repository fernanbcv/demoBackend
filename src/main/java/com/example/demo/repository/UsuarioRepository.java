package com.example.demo.repository;


import com.example.demo.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // No hace falta implementar nada, JpaRepository ya trae:
    // save(), findAll(), findById(), deleteById(), etc.

    Usuario findByNombre(String nombre);
}
