/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package MeetingPlannerCR.demo.service;

import MeetingPlannerCR.demo.model.Reunion;
import java.util.List;

/**
 *
 * @author mgonz
 */
public interface ReunionService {
    
    public List<Reunion> getReuniones();
    public void save(Reunion reunion);
    
}

