package com.apnakhayaal.demo.controller;

import com.apnakhayaal.demo.dto.MedicationDTO;
import com.apnakhayaal.demo.model.Medication;
import com.apnakhayaal.demo.service.MedicationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medication")
public class MedicationController {

    @Autowired
    private MedicationService medicationService;

    @PostMapping("/add")
    public String createMedication(
            @RequestBody MedicationDTO request) {

        return medicationService.createMedication(request);
    }
    @GetMapping("/patient/{patientId}")
    public List<Medication> getMedicationsByPatientId(
            @PathVariable Integer patientId) {

        return medicationService.getMedicationsByPatientId(patientId);
    }

    @PutMapping("/update")
    public String updateMedication(
            @RequestBody MedicationDTO request) {

        return medicationService.updateMedication(request);
    }

    @DeleteMapping("/delete/{medicationId}/{patientId}")
    public String deleteMedication(
            @PathVariable Integer medicationId,
            @PathVariable Integer patientId) {

        return medicationService.deleteMedication(
                medicationId, patientId);
    }
}