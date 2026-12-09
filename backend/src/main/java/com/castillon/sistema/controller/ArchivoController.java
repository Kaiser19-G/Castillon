package com.castillon.sistema.controller;

import com.castillon.sistema.common.ApiResponse;
import com.castillon.sistema.service.FileStorageService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/archivos")
public class ArchivoController {

    private final FileStorageService fileStorageService;

    public ArchivoController(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<String> subir(@RequestParam("archivo") MultipartFile archivo) {
        return ApiResponse.ok("Imagen subida", fileStorageService.store(archivo));
    }

    @DeleteMapping
    public ApiResponse<Void> eliminar(@RequestParam String url) {
        fileStorageService.delete(url);
        return ApiResponse.ok("Imagen eliminada", null);
    }
}
