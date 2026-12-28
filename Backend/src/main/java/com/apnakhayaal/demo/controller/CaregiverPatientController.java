package com.apnakhayaal.demo.controller;

import com.apnakhayaal.demo.dto.CaregiverPatientDTO;
import com.apnakhayaal.demo.model.CaregiverPatient;
import com.apnakhayaal.demo.service.CaregiverPatientService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/caregiver-patient")
public class CaregiverPatientController {

    @Autowired
    private CaregiverPatientService caregiverPatientService;

    @PostMapping("/link")
    public String linkCaregiverPatient(
            @RequestBody CaregiverPatientDTO request) {

        return caregiverPatientService.linkCaregiverPatient(request);
    }
    @GetMapping("/patients/{caregiverId}")
    public List<CaregiverPatient> getPatientsByCaregiverId(
            @PathVariable Integer caregiverId) {

        return caregiverPatientService.getPatientsByCaregiverId(caregiverId);
    }
    @DeleteMapping("/unlink/{caregiverId}/{patientId}")
    public String unlinkCaregiverPatient(
            @PathVariable Integer caregiverId,
            @PathVariable Integer patientId) {

        return caregiverPatientService.unlinkCaregiverPatient(
                caregiverId, patientId);
    }
}