/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MeetingPlannerCR.demo.service;

import MeetingPlannerCR.demo.model.Sala;
import MeetingPlannerCR.demo.repository.SalaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author mgonz
 */
@Service
public class SalaServiceImpl implements SalaService {
    
    @Autowired
    private SalaRepository salaRepository;
    
    @Override
    @Transactional(readOnly = true)
    public List<Sala> getSalas(){
        return salaRepository.findAll();
    }
    
    @Override
    @Transactional
    public void save(Sala sala){
        salaRepository.save(sala);
    }
    
}
