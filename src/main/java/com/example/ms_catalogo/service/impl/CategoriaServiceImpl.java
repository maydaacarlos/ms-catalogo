package com.example.ms_catalogo.service.impl;

import com.example.ms_catalogo.entity.Categoria;
import com.example.ms_catalogo.repository.CategoriaRepository;
import com.example.ms_catalogo.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class CategoriaServiceImpl implements CategoriaService {
    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    public @NonNull List<Categoria> listar() {
        return Objects.requireNonNull(categoriaRepository.findAll());
    }

    @Override
    public @NonNull Categoria guardar(@NonNull Categoria categoria) {
        return Objects.requireNonNull(categoriaRepository.save(categoria));
    }

    @Override
    public @NonNull Categoria actualizar(@NonNull Categoria categoria) {
        return Objects.requireNonNull(categoriaRepository.save(categoria));
    }

    @Override
    public @NonNull Optional<Categoria> listarPorId(@NonNull Integer id) {
        return Objects.requireNonNull(categoriaRepository.findById(Objects.requireNonNull(id)));
    }

    @Override
    public void eliminarPorId(@NonNull Integer id) {
        categoriaRepository.deleteById(Objects.requireNonNull(id));
    }
}