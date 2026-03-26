package com.example.ms_catalogo.service.impl;

import com.example.ms_catalogo.entity.Asesor;
import com.example.ms_catalogo.repository.AsesorRepository;
import com.example.ms_catalogo.service.AsesorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class AsesorServiceImpl implements AsesorService {

    @Autowired
    private AsesorRepository asesorRepository;

    @Override
    public @NonNull List<Asesor> listar() {
        return Objects.requireNonNull(asesorRepository.findAll());
    }

    @Override
    public @NonNull Asesor guardar(@NonNull Asesor asesor) {
        return Objects.requireNonNull(asesorRepository.save(asesor));
    }

    @Override
    public @NonNull Asesor actualizar(@NonNull Asesor asesor) {
        return Objects.requireNonNull(asesorRepository.save(asesor));
    }

    @Override
    public @NonNull Optional<Asesor> listarPorId(@NonNull Integer id) {
        return Objects.requireNonNull(asesorRepository.findById(Objects.requireNonNull(id)));
    }

    @Override
    public void eliminarPorId(@NonNull Integer id) {
        asesorRepository.deleteById(Objects.requireNonNull(id));
    }
}