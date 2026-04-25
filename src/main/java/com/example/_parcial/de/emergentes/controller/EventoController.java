package com.example._parcial.de.emergentes.controller;

import com.example._parcial.de.emergentes.model.Evento;
import com.example._parcial.de.emergentes.service.EventoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    //codigo revisado, hola mundo
    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping
    public List<Evento> obtenerTodos() {
        return eventoService.obtenerTodos();
    }

    @GetMapping("/filtrar")
    public List<Evento> filtrar(
            @RequestParam(required = false) String ubicacion,
            @RequestParam(required = false) String organizador) {
        return eventoService.obtenerConFiltros(ubicacion, organizador);
    }

    @PostMapping
    public Evento agregar(@RequestBody Evento evento) {
        return eventoService.agregar(evento);
    }

    @PutMapping("/{id}")
    public Evento actualizar(@PathVariable Long id, @RequestBody Evento evento) {
        return eventoService.actualizar(id, evento);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        boolean eliminado = eventoService.eliminar(id);
        return eliminado ? "Evento eliminado" : "Evento no encontrado";
    }
}


//Comentario agregado por el usuario "Lhw819" en git