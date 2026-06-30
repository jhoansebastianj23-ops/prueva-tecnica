package com.example.tareas.repository;

import com.example.tareas.model.EstadoTarea;
import com.example.tareas.model.PrioridadTarea;
import com.example.tareas.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {

    List<Tarea> findByEstado(EstadoTarea estado);

    List<Tarea> findByPrioridad(PrioridadTarea prioridad);

    List<Tarea> findByTituloContainingIgnoreCase(String titulo);

}