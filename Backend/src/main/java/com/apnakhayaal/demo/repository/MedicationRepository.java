package com.apnakhayaal.demo.repository;

import com.apnakhayaal.demo.model.Medication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class MedicationRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int saveMedication(Medication medication) {

        String sql = "INSERT INTO medications " +
                "(patient_id, medicine_name, dosage, frequency, " +
                "start_date, end_date, instructions) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        return jdbcTemplate.update(sql,
                medication.getPatientId(),
                medication.getMedicineName(),
                medication.getDosage(),
                medication.getFrequency(),
                medication.getStartDate(),
                medication.getEndDate(),
                medication.getInstructions());
    }

    public List<Medication> getMedicationsByPatientId(Integer patientId) {

        String sql = "SELECT * FROM medications WHERE patient_id = ?";

        RowMapper<Medication> rowMapper = new RowMapper<Medication>() {

            @Override
            public Medication mapRow(ResultSet rs, int rowNum)
                    throws SQLException {

                Medication medication = new Medication();

                medication.setMedicationId(rs.getInt("medication_id"));
                medication.setPatientId(rs.getInt("patient_id"));
                medication.setMedicineName(rs.getString("medicine_name"));
                medication.setDosage(rs.getString("dosage"));
                medication.setFrequency(rs.getString("frequency"));

                if (rs.getDate("start_date") != null) {
                    medication.setStartDate(
                            rs.getDate("start_date").toLocalDate());
                }

                if (rs.getDate("end_date") != null) {
                    medication.setEndDate(
                            rs.getDate("end_date").toLocalDate());
                }

                medication.setInstructions(rs.getString("instructions"));

                if (rs.getTimestamp("created_at") != null) {
                    medication.setCreatedAt(
                            rs.getTimestamp("created_at").toLocalDateTime());
                }

                return medication;
            }
        };

        return jdbcTemplate.query(sql, rowMapper, patientId);
    }
    public int updateMedication(Medication medication) {

        String sql = "UPDATE medications SET " +
                "medicine_name = ?, " +
                "dosage = ?, " +
                "frequency = ?, " +
                "start_date = ?, " +
                "end_date = ?, " +
                "instructions = ? " +
                "WHERE medication_id = ? AND patient_id = ?";

        return jdbcTemplate.update(sql,
                medication.getMedicineName(),
                medication.getDosage(),
                medication.getFrequency(),
                medication.getStartDate(),
                medication.getEndDate(),
                medication.getInstructions(),
                medication.getMedicationId(),
                medication.getPatientId());
    }

    public int deleteMedication(Integer medicationId, Integer patientId) {

        String sql = "DELETE FROM medications " +
                "WHERE medication_id = ? AND patient_id = ?";

        return jdbcTemplate.update(sql, medicationId, patientId);
    }
}