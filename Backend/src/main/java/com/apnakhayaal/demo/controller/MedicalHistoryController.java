package com.apnakhayaal.demo.controller;

import com.apnakhayaal.demo.dto.MedicalHistoryDTO;
import com.apnakhayaal.demo.model.MedicalHistory;
import com.apnakhayaal.demo.service.MedicalHistoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-history")
public class MedicalHistoryController {

    @Autowired
    private MedicalHistoryService medicalHistoryService;

    @PostMapping("/add")
    public String createMedicalHistory(
            @RequestBody MedicalHistoryDTO request) {

        return medicalHistoryService.createMedicalHistory(request);
    }
    @GetMapping("/patient/{patientId}")
    public List<MedicalHistory> getMedicalHistoryByPatientId(
            @PathVariable Integer patientId) {

        return medicalHistoryService.getMedicalHistoryByPatientId(patientId);
    }
    @PutMapping("/update")
    public String updateMedicalHistory(@RequestBody MedicalHistoryDTO request) {
        return medicalHistoryService.updateMedicalHistory(request);
    }
    @DeleteMapping("/delete/{historyId}/{patientId}")
    public String deleteMedicalHistory(
            @PathVariable Integer historyId,
            @PathVariable Integer patientId) {

        return medicalHistoryService.deleteMedicalHistory(historyId, patientId);
    }
}