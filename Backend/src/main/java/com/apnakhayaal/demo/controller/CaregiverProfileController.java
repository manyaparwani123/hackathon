
package com.apnakhayaal.demo.controller;

import com.apnakhayaal.demo.dto.CaregiverProfileDTO;
import com.apnakhayaal.demo.model.CaregiverProfile;
import com.apnakhayaal.demo.service.CaregiverProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/caregiver")
public class CaregiverProfileController {

    @Autowired
    private CaregiverProfileService caregiverProfileService;

    @PostMapping("/profile")
    public String createCaregiverProfile(
            @RequestBody CaregiverProfileDTO request) {

        return caregiverProfileService.createCaregiverProfile(request);
    }
    @GetMapping("/profile/{caregiverId}")
    public CaregiverProfile getCaregiverProfile(
            @PathVariable Integer caregiverId) {

        return caregiverProfileService.getCaregiverProfile(caregiverId);
    }
    @PutMapping("/profile")
    public String updateCaregiverProfile(
            @RequestBody CaregiverProfileDTO request) {

        return caregiverProfileService.updateCaregiverProfile(request);
    }
    @DeleteMapping("/profile/{caregiverId}")
    public String deleteCaregiverProfile(
            @PathVariable Integer caregiverId) {

        return caregiverProfileService.deleteCaregiverProfile(caregiverId);
    }
}

