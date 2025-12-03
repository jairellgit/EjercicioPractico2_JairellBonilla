package com.ejercicio.practico2.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.ejercicio.practico2.domain.Usuario;
import com.ejercicio.practico2.domain.Rol;
import com.ejercicio.practico2.service.UsuarioService;
import com.ejercicio.practico2.service.RolService;

@Controller
@RequestMapping("/reportes")
public class ReporteController {

    private final UsuarioService usuarioService;
    private final RolService rolService;

    public ReporteController(UsuarioService usuarioService, RolService rolService) {
        this.usuarioService = usuarioService;
        this.rolService = rolService;
    }

    @GetMapping
    public String reportePrincipal(Model model) {
        model.addAttribute("roles", rolService.listar());
        model.addAttribute("usuariosPorFecha", usuarioService.listarOrdenadosPorFecha());
        model.addAttribute("activos", usuarioService.contarActivos());
        model.addAttribute("inactivos", usuarioService.contarInactivos());
        return "reportes/reportes";
    }

    @GetMapping("/por-rol")
    public String reportePorRol(@RequestParam("rolId") Long rolId, Model model) {
        Rol rol = rolService.obtenerPorId(rolId);
        List<Usuario> lista = usuarioService.buscarPorRol(rol);
        model.addAttribute("roles", rolService.listar());
        model.addAttribute("usuariosPorRol", lista);
        model.addAttribute("rolSeleccionado", rol);
        model.addAttribute("usuariosPorFecha", usuarioService.listarOrdenadosPorFecha());
        model.addAttribute("activos", usuarioService.contarActivos());
        model.addAttribute("inactivos", usuarioService.contarInactivos());
        return "reportes/reportes";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam("texto") String texto, Model model) {
        List<Usuario> lista = usuarioService.buscarPorEmailONombre(texto);
        model.addAttribute("roles", rolService.listar());
        model.addAttribute("usuariosBusqueda", lista);
        model.addAttribute("textoBusqueda", texto);
        model.addAttribute("usuariosPorFecha", usuarioService.listarOrdenadosPorFecha());
        model.addAttribute("activos", usuarioService.contarActivos());
        model.addAttribute("inactivos", usuarioService.contarInactivos());
        return "reportes/reportes";
    }

    @GetMapping("/rango-fechas")
    public String rangoFechas(@RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
                              @RequestParam("fin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin,
                              Model model) {
        List<Usuario> lista = usuarioService.buscarPorRangoFechas(inicio, fin);
        model.addAttribute("roles", rolService.listar());
        model.addAttribute("usuariosRango", lista);
        model.addAttribute("inicio", inicio);
        model.addAttribute("fin", fin);
        model.addAttribute("usuariosPorFecha", usuarioService.listarOrdenadosPorFecha());
        model.addAttribute("activos", usuarioService.contarActivos());
        model.addAttribute("inactivos", usuarioService.contarInactivos());
        return "reportes/reportes";
    }
}
