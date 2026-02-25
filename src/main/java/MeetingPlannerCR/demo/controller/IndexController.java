/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MeetingPlannerCR.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author mgonz
 */
@Controller
public class IndexController {
    
        @GetMapping("/")
    public String index(){
        return "redirect:/salas";
    }
    
}
