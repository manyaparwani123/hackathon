
package com.apnakhayaal.demo.controller;

import com.apnakhayaal.demo.dto.PatientProfileDTO;
import com.apnakhayaal.demo.model.PatientProfile;
import com.apnakhayaal.demo.service.PatientProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patient")
public class PatientProfileController {

    @Autowired
    private PatientProfileService patientProfileService;

    @PostMapping("/profile")
    public String createPatientProfile(@RequestBody PatientProfileDTO request) {

        return patientProfileService.createPatientProfile(request);
    }

    @GetMapping("/profile/{patientId}")
    public PatientProfile getPatientProfile(@PathVariable Integer patientId) {

        return patientProfileService.getPatientProfile(patientId);
    }

    @PutMapping("/profile")
    public String updatePatientProfile(@RequestBody PatientProfileDTO request) {

        return patientProfileService.updatePatientProfile(request);
    }

    @DeleteMapping("/profile/{patientId}")
    public String deletePatientProfile(@PathVariable Integer patientId) {

        return patientProfileService.deletePatientProfile(patientId);
    }


}

