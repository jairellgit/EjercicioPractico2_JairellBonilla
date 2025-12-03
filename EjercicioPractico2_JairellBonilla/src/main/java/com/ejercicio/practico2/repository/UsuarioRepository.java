package com.ejercicio.practico2.repository;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ejercicio.practico2.domain.Usuario;
import com.ejercicio.practico2.domain.Rol;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Usuario findByEmail(String email);

    // Consultas avanzadas
    List<Usuario> findByRol(Rol rol);

    List<Usuario> findByFechaCreacionBetween(LocalDateTime inicio, LocalDateTime fin);

    List<Usuario> findByEmailContainingIgnoreCaseOrNombreContainingIgnoreCase(String email, String nombre);

    long countByActivoTrue();
    long countByActivoFalse();

    List<Usuario> findAllByOrderByFechaCreacionDesc();
}
