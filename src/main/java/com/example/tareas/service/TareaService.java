package com.example.tareas.service;

import com.example.tareas.dto.request.TareaRequest;
import com.example.tareas.dto.response.TareaResponse;
import com.example.tareas.model.EstadoTarea;
import com.example.tareas.model.PrioridadTarea;

import java.util.List;

public interface TareaService {

    List<TareaResponse> listar();

    TareaResponse buscarPorId(Long id);

    TareaResponse guardar(TareaRequest request);

    TareaResponse actualizar(Long id, TareaRequest request);

    void eliminar(Long id);

    List<TareaResponse> buscarPorEstado(EstadoTarea estado);

    List<TareaResponse> buscarPorPrioridad(PrioridadTarea prioridad);

    List<TareaResponse> buscarPorTitulo(String titulo);

}