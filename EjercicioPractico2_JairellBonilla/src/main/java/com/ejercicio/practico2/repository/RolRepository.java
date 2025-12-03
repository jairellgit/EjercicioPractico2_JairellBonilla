package com.ejercicio.practico2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ejercicio.practico2.domain.Rol;

public interface RolRepository extends JpaRepository<Rol, Long> {

    Rol findByNombre(String nombre);
}
