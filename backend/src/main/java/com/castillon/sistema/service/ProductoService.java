package com.castillon.sistema.service;

import com.castillon.sistema.domain.Producto;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.CategoriaRepository;
import com.castillon.sistema.repository.ProductoRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ProductoService {
    private final ProductoRepository repository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository repository, CategoriaRepository categoriaRepository) {
        this.repository = repository;
        this.categoriaRepository = categoriaRepository;
    }

    private void validateReferences(Producto entity) {
        if (entity.getIdCategoria() != null && !categoriaRepository.existsById(entity.getIdCategoria())) {
            throw new InvalidReferenceException("CATEGORIA", entity.getIdCategoria());
        }
    }

    public List<Producto> findAll() {
        return repository.findAll();
    }

    public Page<Producto> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Producto findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto", id));
    }

    @Transactional
    public Producto create(Producto entity) {
        validateReferences(entity);
        entity.setIdProducto(null);
        return repository.save(entity);
    }

    @Transactional
    public Producto update(Integer id, Producto entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdProducto(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
