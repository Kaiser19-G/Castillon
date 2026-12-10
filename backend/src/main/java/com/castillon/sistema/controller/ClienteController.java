package com.castillon.sistema.controller;

import com.castillon.sistema.common.ApiResponse;
import com.castillon.sistema.domain.Cliente;
import com.castillon.sistema.service.ClienteService;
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
import com.castillon.sistema.common.ClienteCompleto;
import java.util.List;

@RestController
@RequestMapping("/api/cliente")
public class ClienteController {
    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<Cliente>> findAll() {
        return ApiResponse.ok(service.findAll());
    }

    @GetMapping("/page")
    public ApiResponse<Page<Cliente>> findPage(@PageableDefault(size = 20) Pageable pageable) {
        return ApiResponse.ok(service.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ApiResponse<Cliente> findById(@PathVariable Integer id) {
        return ApiResponse.ok(service.findById(id));
    }

    /** Datos completos (persona o empresa) de un cliente, para editarlo. */
    @GetMapping("/{id}/completo")
    public ApiResponse<ClienteCompleto> findCompleto(@PathVariable Integer id) {
        return ApiResponse.ok(service.findCompleto(id));
    }

    /** Nuevo cliente: inserta PERSONA o EMPRESA y el trigger de la BD crea el CLIENTE. */
    @PostMapping("/completo")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Cliente> crearCompleto(@Valid @RequestBody ClienteCompleto request) {
        return ApiResponse.ok("Cliente registrado", service.crearCompleto(request));
    }

    /** Edita los datos de la persona/empresa del cliente y su estado. */
    @PutMapping("/{id}/completo")
    public ApiResponse<Cliente> actualizarCompleto(@PathVariable Integer id, @Valid @RequestBody ClienteCompleto request) {
        return ApiResponse.ok("Cliente actualizado", service.actualizarCompleto(id, request));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Cliente> create(@Valid @RequestBody Cliente entity) {
        return ApiResponse.ok("Registro creado", service.create(entity));
    }

    @PutMapping("/{id}")
    public ApiResponse<Cliente> update(@PathVariable Integer id, @Valid @RequestBody Cliente entity) {
        return ApiResponse.ok("Registro actualizado", service.update(id, entity));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ApiResponse.ok("Registro eliminado", null);
    }
}
