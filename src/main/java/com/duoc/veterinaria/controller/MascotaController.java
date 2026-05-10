package com.duoc.veterinaria.controller;

import com.duoc.veterinaria.service.MascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class MascotaController {

    @Autowired
    private MascotaService mascotaService;

    @GetMapping("/mascotas")
    public String listarMascotas(Model model) {
        model.addAttribute("mascotas", mascotaService.obtenerMascotasDisponibles());
        return "mascotas";
    }

    @GetMapping("/adopcion/solicitar/{id}")
    public String solicitarAdopcion(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("mensajeExito", "¡Solicitud enviada con éxito para la mascota!");
        return "redirect:/mascotas"; 
    }
}