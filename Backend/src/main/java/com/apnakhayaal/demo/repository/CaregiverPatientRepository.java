package com.apnakhayaal.demo.repository;

import com.apnakhayaal.demo.model.CaregiverPatient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CaregiverPatientRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int linkCaregiverPatient(CaregiverPatient relationship) {

        String sql = "INSERT INTO caregiver_patient " +
                "(caregiver_id, patient_id, relationship) " +
                "VALUES (?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                relationship.getCaregiverId(),
                relationship.getPatientId(),
                relationship.getRelationship()
        );
    }
    public List<CaregiverPatient> getPatientsByCaregiverId(Integer caregiverId) {

        String sql = "SELECT * FROM caregiver_patient WHERE caregiver_id = ?";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            CaregiverPatient relationship = new CaregiverPatient();

            relationship.setId(rs.getInt("id"));
            relationship.setCaregiverId(rs.getInt("caregiver_id"));
            relationship.setPatientId(rs.getInt("patient_id"));
            relationship.setRelationship(rs.getString("relationship"));
            relationship.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

            return relationship;
        }, caregiverId);
    }
    public int unlinkCaregiverPatient(Integer caregiverId, Integer patientId) {

        String sql = "DELETE FROM caregiver_patient " +
                "WHERE caregiver_id = ? AND patient_id = ?";

        return jdbcTemplate.update(sql, caregiverId, patientId);
    }
}