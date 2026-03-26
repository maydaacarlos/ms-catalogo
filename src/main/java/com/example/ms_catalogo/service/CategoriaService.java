package com.example.ms_catalogo.service;

import com.example.ms_catalogo.entity.Categoria;
import org.springframework.lang.NonNull;

import java.util.List;
import java.util.Optional;

public interface CategoriaService {
    @NonNull
    List<Categoria> listar();

    @NonNull
    Categoria guardar(@NonNull Categoria categoria);

    @NonNull
    Categoria actualizar(@NonNull Categoria categoria);

    @NonNull
    Optional<Categoria> listarPorId(@NonNull Integer id);

    void eliminarPorId(@NonNull Integer id);
}
