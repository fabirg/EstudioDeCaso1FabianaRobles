/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package MeetingPlannerCR.demo.repository;

import MeetingPlannerCR.demo.model.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author mgonz
 */
public interface SalaRepository extends JpaRepository<Sala, Long> {
    
}