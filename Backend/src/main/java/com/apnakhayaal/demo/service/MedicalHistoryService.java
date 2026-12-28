package com.apnakhayaal.demo.service;

import com.apnakhayaal.demo.dto.MedicalHistoryDTO;
import com.apnakhayaal.demo.model.MedicalHistory;
import com.apnakhayaal.demo.repository.MedicalHistoryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalHistoryService {

    @Autowired
    private MedicalHistoryRepository medicalHistoryRepository;

    public String createMedicalHistory(MedicalHistoryDTO request) {

        MedicalHistory history = new MedicalHistory();

        history.setPatientId(request.getPatientId());
        history.setConditionName(request.getConditionName());
        history.setDiagnosisDate(request.getDiagnosisDate());
        history.setTreatment(request.getTreatment());
        history.setSurgeryHistory(request.getSurgeryHistory());
        history.setMedicalNotes(request.getMedicalNotes());

        int result = medicalHistoryRepository.saveMedicalHistory(history);

        if (result > 0) {
            return "Medical history added successfully";
        } else {
            return "Unable to add medical history";
        }
    }

    public List<MedicalHistory> getMedicalHistoryByPatientId(Integer patientId) {

        return medicalHistoryRepository.getMedicalHistoryByPatientId(patientId);
    }

    public String updateMedicalHistory(MedicalHistoryDTO request) {

        MedicalHistory history = new MedicalHistory();

        history.setHistoryId(request.getHistoryId());
        history.setPatientId(request.getPatientId());
        history.setConditionName(request.getConditionName());
        history.setDiagnosisDate(request.getDiagnosisDate());
        history.setTreatment(request.getTreatment());
        history.setSurgeryHistory(request.getSurgeryHistory());
        history.setMedicalNotes(request.getMedicalNotes());

        int result = medicalHistoryRepository.updateMedicalHistory(history);

        if (result > 0) {
            return "Medical history updated successfully";
        } else {
            return "Medical history not found";
        }
    }
    public String deleteMedicalHistory(Integer historyId, Integer patientId) {

        int result = medicalHistoryRepository.deleteMedicalHistory(historyId, patientId);

        if (result > 0) {
            return "Medical history deleted successfully";
        } else {
            return "Medical history not found";
        }
    }
}