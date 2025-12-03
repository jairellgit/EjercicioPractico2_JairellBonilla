package com.ejercicio.practico2.service;

import java.time.LocalDateTime;
import java.util.List;
import com.ejercicio.practico2.domain.Rol;
import com.ejercicio.practico2.domain.Usuario;

public interface UsuarioService {

    List<Usuario> listar();
    Usuario obtenerPorId(Long id);
    Usuario guardar(Usuario usuario);
    void eliminar(Long id);

    List<Usuario> buscarPorRol(Rol rol);
    List<Usuario> buscarPorRangoFechas(LocalDateTime inicio, LocalDateTime fin);
    List<Usuario> buscarPorEmailONombre(String texto);
    long contarActivos();
    long contarInactivos();
    List<Usuario> listarOrdenadosPorFecha();
}
