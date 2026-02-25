/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MeetingPlannerCR.demo.controller;

import MeetingPlannerCR.demo.model.Sala;
import MeetingPlannerCR.demo.service.SalaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author mgonz
 */
@Controller
@RequestMapping("/salas")
public class SalaController {
    
    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @GetMapping("")
    public String listado(Model model) {
        model.addAttribute("salas", salaService.getSalas());
        model.addAttribute("sala", new Sala());
        return "sala/listado";
    }

    @GetMapping("/nueva")
    public String nuevaSala(Model model) {
        model.addAttribute("sala", new Sala());
        return "sala/modifica";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Sala sala) {
        salaService.save(sala);
        return "redirect:/salas";
    }
}