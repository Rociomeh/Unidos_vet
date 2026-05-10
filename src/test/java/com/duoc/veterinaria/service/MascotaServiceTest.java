package com.duoc.veterinaria.service;

import com.duoc.veterinaria.model.Mascota;
import com.duoc.veterinaria.repository.MascotaRepository;
import com.duoc.veterinaria.service.MascotaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class MascotaServiceTest {

    @Mock
    private MascotaRepository mascotaRepository;

    @InjectMocks
    private MascotaService mascotaService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testObtenerMascotasDisponibles() {
        Mascota m1 = new Mascota();
        m1.setNombre("Luna");
        m1.setEstadoAdopcion("Disponible");
        
        when(mascotaRepository.findByEstadoAdopcion("Disponible")).thenReturn(Arrays.asList(m1));

        List<Mascota> resultado = mascotaService.obtenerMascotasDisponibles();

        assertEquals(1, resultado.size());
        assertEquals("Luna", resultado.get(0).getNombre());
    }
}