package com.ejercicio.practico2.service;

import java.util.List;
import com.ejercicio.practico2.domain.Rol;

public interface RolService {

    List<Rol> listar();
    Rol obtenerPorId(Long id);
    Rol guardar(Rol rol);
    void eliminar(Long id);
}
