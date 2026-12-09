package com.castillon.sistema.controller;

import com.castillon.sistema.common.ApiResponse;
import com.castillon.sistema.domain.Departamento;
import com.castillon.sistema.service.DepartamentoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/departamento")
public class DepartamentoController {
    private final DepartamentoService service;

    public DepartamentoController(DepartamentoService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<Departamento>> findAll() {
        return ApiResponse.ok(service.findAll());
    }

    @GetMapping("/page")
    public ApiResponse<Page<Departamento>> findPage(@PageableDefault(size = 20) Pageable pageable) {
        return ApiResponse.ok(service.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ApiResponse<Departamento> findById(@PathVariable Integer id) {
        return ApiResponse.ok(service.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Departamento> create(@Valid @RequestBody Departamento entity) {
        return ApiResponse.ok("Registro creado", service.create(entity));
    }

    @PutMapping("/{id}")
    public ApiResponse<Departamento> update(@PathVariable Integer id, @Valid @RequestBody Departamento entity) {
        return ApiResponse.ok("Registro actualizado", service.update(id, entity));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ApiResponse.ok("Registro eliminado", null);
    }
}
