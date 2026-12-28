
package com.apnakhayaal.demo.service;

import com.apnakhayaal.demo.dto.CaregiverProfileDTO;
import com.apnakhayaal.demo.model.CaregiverProfile;
import com.apnakhayaal.demo.repository.CaregiverProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CaregiverProfileService {

    @Autowired
    private CaregiverProfileRepository caregiverProfileRepository;

    public String createCaregiverProfile(CaregiverProfileDTO request) {

        CaregiverProfile profile = new CaregiverProfile();

        profile.setCaregiverId(request.getCaregiverId());
        profile.setRelationship(request.getRelationship());
        profile.setOccupation(request.getOccupation());
        profile.setAddress(request.getAddress());
        profile.setEmergencyContact(request.getEmergencyContact());

        int result = caregiverProfileRepository.saveCaregiverProfile(profile);

        if (result == 1) {
            return "Caregiver profile created successfully";
        }

        return "Unable to create caregiver profile";
    }
    public CaregiverProfile getCaregiverProfile(Integer caregiverId) {
        return caregiverProfileRepository.getCaregiverProfile(caregiverId);
    }
    public String updateCaregiverProfile(CaregiverProfileDTO request) {

        CaregiverProfile profile = new CaregiverProfile();

        profile.setCaregiverId(request.getCaregiverId());
        profile.setRelationship(request.getRelationship());
        profile.setOccupation(request.getOccupation());
        profile.setAddress(request.getAddress());
        profile.setEmergencyContact(request.getEmergencyContact());

        int result = caregiverProfileRepository.updateCaregiverProfile(profile);

        if (result > 0) {
            return "Caregiver profile updated successfully";
        } else {
            return "Caregiver profile not found";
        }
    }
    public String deleteCaregiverProfile(Integer caregiverId) {

        int result = caregiverProfileRepository.deleteCaregiverProfile(caregiverId);

        if (result > 0) {
            return "Caregiver profile deactivated successfully";
        } else {
            return "Caregiver profile not found or already deactivated";
        }
    }
}

