package com.example.tareas.controller;

import com.example.tareas.dto.request.TareaRequest;
import com.example.tareas.dto.response.TareaResponse;
import com.example.tareas.model.EstadoTarea;
import com.example.tareas.model.PrioridadTarea;
import com.example.tareas.service.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    @Autowired
    private TareaService service;

    @GetMapping
    public List<TareaResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public TareaResponse buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public TareaResponse guardar(@RequestBody TareaRequest request) {
        return service.guardar(request);
    }

    @PutMapping("/{id}")
    public TareaResponse actualizar(@PathVariable Long id,
                                    @RequestBody TareaRequest request) {
        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @GetMapping("/filtrar/estado")
    public List<TareaResponse> buscarPorEstado(@RequestParam EstadoTarea estado) {
        return service.buscarPorEstado(estado);
    }

    @GetMapping("/filtrar/prioridad")
    public List<TareaResponse> buscarPorPrioridad(@RequestParam PrioridadTarea prioridad) {
        return service.buscarPorPrioridad(prioridad);
    }

    @GetMapping("/buscar")
    public List<TareaResponse> buscarPorTitulo(@RequestParam String q) {
        return service.buscarPorTitulo(q);
    }
}