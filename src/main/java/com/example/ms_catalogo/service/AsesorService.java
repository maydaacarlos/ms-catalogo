package com.example.ms_catalogo.service;

import com.example.ms_catalogo.entity.Asesor;
import org.springframework.lang.NonNull;
import java.util.List;
import java.util.Optional;

public interface AsesorService {
    @NonNull
    List<Asesor> listar();

    @NonNull
    Asesor guardar(@NonNull Asesor asesor);

    @NonNull
    Asesor actualizar(@NonNull Asesor asesor);

    @NonNull
    Optional<Asesor> listarPorId(@NonNull Integer id);

    void eliminarPorId(@NonNull Integer id);
}
