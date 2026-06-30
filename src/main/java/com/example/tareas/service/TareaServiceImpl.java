package com.example.tareas.service;

import com.example.tareas.dto.request.TareaRequest;
import com.example.tareas.dto.response.TareaResponse;
import com.example.tareas.model.EstadoTarea;
import com.example.tareas.model.PrioridadTarea;
import com.example.tareas.model.Tarea;
import com.example.tareas.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TareaServiceImpl implements TareaService {

    @Autowired
    private TareaRepository repository;

    @Override
    public List<TareaResponse> listar() {

        List<Tarea> tareas = repository.findAll();
        List<TareaResponse> respuesta = new ArrayList<>();

        for (Tarea tarea : tareas) {
            respuesta.add(convertirResponse(tarea));
        }

        return respuesta;
    }

    @Override
    public TareaResponse buscarPorId(Long id) {

        Optional<Tarea> tarea = repository.findById(id);

        if (tarea.isPresent()) {
            return convertirResponse(tarea.get());
        }

        return null;
    }

    @Override
    public TareaResponse guardar(TareaRequest request) {

        Tarea tarea = new Tarea();

        tarea.setTitulo(request.getTitulo());
        tarea.setDescripcion(request.getDescripcion());
        tarea.setEstado(request.getEstado());
        tarea.setPrioridad(request.getPrioridad());

        Tarea nueva = repository.save(tarea);

        return convertirResponse(nueva);
    }

    @Override
    public TareaResponse actualizar(Long id, TareaRequest request) {

        Optional<Tarea> buscar = repository.findById(id);

        if (buscar.isPresent()) {

            Tarea tarea = buscar.get();

            tarea.setTitulo(request.getTitulo());
            tarea.setDescripcion(request.getDescripcion());
            tarea.setEstado(request.getEstado());
            tarea.setPrioridad(request.getPrioridad());

            repository.save(tarea);

            return convertirResponse(tarea);
        }

        return null;
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<TareaResponse> buscarPorEstado(EstadoTarea estado) {

        List<Tarea> tareas = repository.findByEstado(estado);
        List<TareaResponse> respuesta = new ArrayList<>();

        for (Tarea tarea : tareas) {
            respuesta.add(convertirResponse(tarea));
        }

        return respuesta;
    }

    @Override
    public List<TareaResponse> buscarPorPrioridad(PrioridadTarea prioridad) {

        List<Tarea> tareas = repository.findByPrioridad(prioridad);
        List<TareaResponse> respuesta = new ArrayList<>();

        for (Tarea tarea : tareas) {
            respuesta.add(convertirResponse(tarea));
        }

        return respuesta;
    }

    @Override
    public List<TareaResponse> buscarPorTitulo(String titulo) {

        List<Tarea> tareas = repository.findByTituloContainingIgnoreCase(titulo);
        List<TareaResponse> respuesta = new ArrayList<>();

        for (Tarea tarea : tareas) {
            respuesta.add(convertirResponse(tarea));
        }

        return respuesta;
    }

    private TareaResponse convertirResponse(Tarea tarea) {

        TareaResponse response = new TareaResponse();

        response.setId(tarea.getId());
        response.setTitulo(tarea.getTitulo());
        response.setDescripcion(tarea.getDescripcion());
        response.setEstado(tarea.getEstado());
        response.setPrioridad(tarea.getPrioridad());
        response.setFechaCreacion(tarea.getFechaCreacion());
        response.setFechaActualizacion(tarea.getFechaActualizacion());

        return response;
    }
}