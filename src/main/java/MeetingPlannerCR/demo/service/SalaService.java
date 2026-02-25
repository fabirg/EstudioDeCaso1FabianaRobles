/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package MeetingPlannerCR.demo.service;

import MeetingPlannerCR.demo.model.Sala;
import java.util.List;

/**
 *
 * @author mgonz
 */
public interface SalaService {
    
    public List<Sala> getSalas();
    public void save(Sala sala);
    
}
