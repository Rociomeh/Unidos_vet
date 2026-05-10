package com.duoc.veterinaria.service;

import com.duoc.veterinaria.model.Mascota;
import com.duoc.veterinaria.repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    public List<Mascota> obtenerMascotasDisponibles() {
        return mascotaRepository.findByEstadoAdopcion("Disponible");
    }
}