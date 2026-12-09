package com.castillon.sistema.controller;

import com.castillon.sistema.common.ApiResponse;
import com.castillon.sistema.domain.Boleta;
import com.castillon.sistema.service.BoletaService;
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
@RequestMapping("/api/boleta")
public class BoletaController {
    private final BoletaService service;

    public BoletaController(BoletaService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<Boleta>> findAll() {
        return ApiResponse.ok(service.findAll());
    }

    @GetMapping("/page")
    public ApiResponse<Page<Boleta>> findPage(@PageableDefault(size = 20) Pageable pageable) {
        return ApiResponse.ok(service.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ApiResponse<Boleta> findById(@PathVariable Integer id) {
        return ApiResponse.ok(service.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Boleta> create(@Valid @RequestBody Boleta entity) {
        return ApiResponse.ok("Registro creado", service.create(entity));
    }

    @PutMapping("/{id}")
    public ApiResponse<Boleta> update(@PathVariable Integer id, @Valid @RequestBody Boleta entity) {
        return ApiResponse.ok("Registro actualizado", service.update(id, entity));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ApiResponse.ok("Registro eliminado", null);
    }
}
