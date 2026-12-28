package com.apnakhayaal.demo.service;

import com.apnakhayaal.demo.dto.CaregiverPatientDTO;
import com.apnakhayaal.demo.model.CaregiverPatient;
import com.apnakhayaal.demo.repository.CaregiverPatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CaregiverPatientService {

    @Autowired
    private CaregiverPatientRepository caregiverPatientRepository;

    public String linkCaregiverPatient(CaregiverPatientDTO request) {

        CaregiverPatient relationship = new CaregiverPatient();

        relationship.setCaregiverId(request.getCaregiverId());
        relationship.setPatientId(request.getPatientId());
        relationship.setRelationship(request.getRelationship());

        int result = caregiverPatientRepository.linkCaregiverPatient(relationship);

        if (result > 0) {
            return "Caregiver linked with patient successfully";
        } else {
            return "Unable to link caregiver with patient";
        }
    }
    public List<CaregiverPatient> getPatientsByCaregiverId(Integer caregiverId) {

        return caregiverPatientRepository.getPatientsByCaregiverId(caregiverId);
    }
    public String unlinkCaregiverPatient(Integer caregiverId, Integer patientId) {

        int result = caregiverPatientRepository.unlinkCaregiverPatient(
                caregiverId, patientId);

        if (result > 0) {
            return "Caregiver unlinked from patient successfully";
        } else {
            return "Caregiver-patient link not found";
        }
    }
}