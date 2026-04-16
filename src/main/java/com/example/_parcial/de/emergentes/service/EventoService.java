package com.example._parcial.de.emergentes.service;

import com.example._parcial.de.emergentes.model.Evento;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventoService {

    private List<Evento> eventos = new ArrayList<>(List.of(
            new Evento(1L, "Rock en Rio", "2024-09-15", "Rio de Janeiro", "Live Nation", 50000),
            new Evento(2L, "TechConf 2024", "2024-11-20", "San Francisco", "Google", 3000),
            new Evento(3L, "Festival Lollapalooza", "2024-03-18", "Santiago", "C3 Presents", 70000),
            new Evento(4L, "Comic-Con", "2024-07-25", "San Diego", "Comic-Con International", 130000),
            new Evento(5L, "Maratón de NY", "2024-11-03", "Nueva York", "NYRR", 55000)
    ));

    public List<Evento> obtenerTodos() { return eventos; }

    public List<Evento> obtenerConFiltros(String ubicacion, String organizador) {
        return eventos.stream()
                .filter(e -> ubicacion == null || e.getUbicacion().equalsIgnoreCase(ubicacion))
                .filter(e -> organizador == null || e.getOrganizador().equalsIgnoreCase(organizador))
                .collect(Collectors.toList());
    }

    public Evento agregar(Evento evento) {
        evento.setId((long) (eventos.size() + 1));
        eventos.add(evento);
        return evento;
    }

    public Evento actualizar(Long id, Evento eventoActualizado) {
        for (int i = 0; i < eventos.size(); i++) {
            if (eventos.get(i).getId().equals(id)) {
                eventoActualizado.setId(id);
                eventos.set(i, eventoActualizado);
                return eventoActualizado;
            }
        }
        return null;
    }

    public boolean eliminar(Long id) {
        return eventos.removeIf(e -> e.getId().equals(id));
    }
}
