/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MeetingPlannerCR.demo.service;

import MeetingPlannerCR.demo.model.Reunion;
import MeetingPlannerCR.demo.repository.ReunionRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author mgonz
 */
@Service
public class ReunionServiceImpl implements ReunionService {
    
    @Autowired
    private ReunionRepository reunionRepository;
    
    @Override
    @Transactional(readOnly = true)
    public List<Reunion> getReuniones(){
        return reunionRepository.findAll();
    }
    
    @Override
    @Transactional
    public void save(Reunion reunion){
        reunionRepository.save(reunion);
    }
    
}
