
package com.apnakhayaal.demo.service;

import com.apnakhayaal.demo.dto.PatientProfileDTO;
import com.apnakhayaal.demo.model.PatientProfile;
import com.apnakhayaal.demo.repository.PatientProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PatientProfileService {

    @Autowired
    private PatientProfileRepository patientProfileRepository;

    public String createPatientProfile(PatientProfileDTO request) {

        PatientProfile profile = new PatientProfile();

        profile.setPatientId(request.getPatientId());
        profile.setGender(request.getGender());
        profile.setBloodGroup(request.getBloodGroup());
        profile.setDateOfBirth(request.getDateOfBirth());
        profile.setAddress(request.getAddress());
        profile.setHeightCm(request.getHeightCm());
        profile.setWeightKg(request.getWeightKg());
        profile.setAllergies(request.getAllergies());

        int result = patientProfileRepository.savePatientProfile(profile);

        if (result == 1) {
            return "Patient profile created successfully";
        }

        return "Unable to create patient profile";
    }

    public PatientProfile getPatientProfile(Integer patientId) {

        return patientProfileRepository.getPatientProfile(patientId);
    }

    public String updatePatientProfile(PatientProfileDTO request) {

        PatientProfile profile = new PatientProfile();

        profile.setPatientId(request.getPatientId());
        profile.setGender(request.getGender());
        profile.setBloodGroup(request.getBloodGroup());
        profile.setDateOfBirth(request.getDateOfBirth());
        profile.setAddress(request.getAddress());
        profile.setHeightCm(request.getHeightCm());
        profile.setWeightKg(request.getWeightKg());
        profile.setAllergies(request.getAllergies());

        int result = patientProfileRepository.updatePatientProfile(profile);

        if (result == 1) {
            return "Patient profile updated successfully";
        }

        return "Patient profile not found";
    }

    public String deletePatientProfile(Integer patientId) {

        int result = patientProfileRepository.deletePatientProfile(patientId);

        if (result == 1) {
            return "Patient profile deactivated successfully";
        }

        return "Patient profile not found or already deactivated";
    }



}

