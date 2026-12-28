package com.apnakhayaal.demo.repository;

import com.apnakhayaal.demo.model.MedicalHistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MedicalHistoryRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int saveMedicalHistory(MedicalHistory history) {

        String sql = "INSERT INTO medical_history " +
                "(patient_id, condition_name, diagnosis_date, treatment, " +
                "surgery_history, medical_notes) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                history.getPatientId(),
                history.getConditionName(),
                history.getDiagnosisDate(),
                history.getTreatment(),
                history.getSurgeryHistory(),
                history.getMedicalNotes()
        );
    }
    public List<MedicalHistory> getMedicalHistoryByPatientId(Integer patientId) {

        String sql = "SELECT * FROM medical_history WHERE patient_id = ?";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            MedicalHistory history = new MedicalHistory();

            history.setHistoryId(rs.getInt("history_id"));
            history.setPatientId(rs.getInt("patient_id"));
            history.setConditionName(rs.getString("condition_name"));

            if (rs.getDate("diagnosis_date") != null) {
                history.setDiagnosisDate(
                        rs.getDate("diagnosis_date").toLocalDate());
            }

            history.setTreatment(rs.getString("treatment"));
            history.setSurgeryHistory(rs.getString("surgery_history"));
            history.setMedicalNotes(rs.getString("medical_notes"));

            history.setCreatedAt(
                    rs.getTimestamp("created_at").toLocalDateTime());

            return history;
        }, patientId);
    }
    public int updateMedicalHistory(MedicalHistory history) {

        String sql = "UPDATE medical_history SET " +
                "condition_name = ?, " +
                "diagnosis_date = ?, " +
                "treatment = ?, " +
                "surgery_history = ?, " +
                "medical_notes = ? " +
                "WHERE history_id = ? AND patient_id = ?";

        return jdbcTemplate.update(
                sql,
                history.getConditionName(),
                history.getDiagnosisDate(),
                history.getTreatment(),
                history.getSurgeryHistory(),
                history.getMedicalNotes(),
                history.getHistoryId(),
                history.getPatientId()
        );
    }
    public int deleteMedicalHistory(Integer historyId, Integer patientId) {

        String sql = "DELETE FROM medical_history WHERE history_id = ? AND patient_id = ?";

        return jdbcTemplate.update(sql, historyId, patientId);
    }
}