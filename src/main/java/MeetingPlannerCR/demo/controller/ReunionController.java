/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MeetingPlannerCR.demo.controller;

import MeetingPlannerCR.demo.model.Reunion;
import MeetingPlannerCR.demo.service.ReunionService;
import MeetingPlannerCR.demo.service.SalaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author mgonz
 */
@Controller
@RequestMapping("/reuniones")
public class ReunionController {
    
private final ReunionService reunionService;
    private final SalaService salaService;

    public ReunionController(ReunionService reunionService, SalaService salaService) {
        this.reunionService = reunionService;
        this.salaService = salaService;
    }

    @GetMapping("")
    public String listado(Model model) {
        model.addAttribute("reuniones", reunionService.getReuniones());
        model.addAttribute("reunion", new Reunion());
        model.addAttribute("salas", salaService.getSalas());
        return "reunion/listado";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("reunion", new Reunion());
        model.addAttribute("salas", salaService.getSalas());
        return "reunion/modifica";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Reunion reunion) {
        reunionService.save(reunion);
        return "redirect:/reuniones";
    }
}