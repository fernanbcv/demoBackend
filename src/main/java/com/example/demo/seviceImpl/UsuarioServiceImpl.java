package com.example.demo.seviceImpl;

import com.example.demo.entity.Usuario;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.service.UsuarioService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;

    // Constructor inyecta el Repository
    public UsuarioServiceImpl(UsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Usuario> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Optional<Usuario> obtenerPorId(Integer id) {
        return repository.findById(id);
    }

    @Override
    public Usuario crearUsuario(String nombre) {
        if (nombre != null && !nombre.isEmpty()) {
            Usuario usuario = new Usuario();
            usuario.setNombre(nombre);
            return repository.save(usuario); // guarda el usuario en la base de datos
        } else {
            throw new IllegalArgumentException("El parámetro 'nombre' es obligatorio");
        }
    }

    @Override
    public Usuario actualizarUsuario(Integer id, Usuario usuarioActualizado) {
        return repository.findById(id).map(usuario -> {
            usuario.setNombre(usuarioActualizado.getNombre());
            return repository.save(usuario);
        }).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @Override
    public void eliminarUsuario(Integer id) {
        repository.deleteById(id);
    }
}
