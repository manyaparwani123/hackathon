package com.apnakhayaal.demo.service;

import com.apnakhayaal.demo.dto.MedicationDTO;
import com.apnakhayaal.demo.model.Medication;
import com.apnakhayaal.demo.repository.MedicationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicationService {

    @Autowired
    private MedicationRepository medicationRepository;

    public String createMedication(MedicationDTO request) {

        Medication medication = new Medication();

        medication.setPatientId(request.getPatientId());
        medication.setMedicineName(request.getMedicineName());
        medication.setDosage(request.getDosage());
        medication.setFrequency(request.getFrequency());
        medication.setStartDate(request.getStartDate());
        medication.setEndDate(request.getEndDate());
        medication.setInstructions(request.getInstructions());

        int result = medicationRepository.saveMedication(medication);

        if (result > 0) {
            return "Medication added successfully";
        } else {
            return "Unable to add medication";
        }
    }
    public List<Medication> getMedicationsByPatientId(Integer patientId) {

        return medicationRepository.getMedicationsByPatientId(patientId);
    }
    public String updateMedication(MedicationDTO request) {

        Medication medication = new Medication();

        medication.setMedicationId(request.getMedicationId());
        medication.setPatientId(request.getPatientId());
        medication.setMedicineName(request.getMedicineName());
        medication.setDosage(request.getDosage());
        medication.setFrequency(request.getFrequency());
        medication.setStartDate(request.getStartDate());
        medication.setEndDate(request.getEndDate());
        medication.setInstructions(request.getInstructions());

        int result = medicationRepository.updateMedication(medication);

        if (result > 0) {
            return "Medication updated successfully";
        } else {
            return "Medication not found";
        }
    }
    public String deleteMedication(Integer medicationId, Integer patientId) {

        int result = medicationRepository.deleteMedication(
                medicationId, patientId);

        if (result > 0) {
            return "Medication deleted successfully";
        } else {
            return "Medication not found";
        }
    }
}