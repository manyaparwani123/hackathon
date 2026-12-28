
package com.apnakhayaal.demo.repository;

import com.apnakhayaal.demo.model.PatientProfile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PatientProfileRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int savePatientProfile(PatientProfile profile) {

        String sql = "INSERT INTO patient_profiles " +
                "(patient_id, gender, blood_group, date_of_birth, " +
                "address, height_cm, weight_kg, allergies) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                profile.getPatientId(),
                profile.getGender(),
                profile.getBloodGroup(),
                profile.getDateOfBirth(),
                profile.getAddress(),
                profile.getHeightCm(),
                profile.getWeightKg(),
                profile.getAllergies()
        );
    }

    public PatientProfile getPatientProfile(Integer patientId) {

        String sql = "SELECT * FROM patient_profiles " +
                "WHERE patient_id = ? AND is_active = TRUE";

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {

            PatientProfile profile = new PatientProfile();

            profile.setPatientId(rs.getInt("patient_id"));
            profile.setGender(rs.getString("gender"));
            profile.setBloodGroup(rs.getString("blood_group"));
            profile.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
            profile.setAddress(rs.getString("address"));
            profile.setHeightCm(rs.getDouble("height_cm"));
            profile.setWeightKg(rs.getDouble("weight_kg"));
            profile.setAllergies(rs.getString("allergies"));

            return profile;

        }, patientId);
    }

    public int updatePatientProfile(PatientProfile profile) {

        String sql = "UPDATE patient_profiles SET " +
                "gender = ?, " +
                "blood_group = ?, " +
                "date_of_birth = ?, " +
                "address = ?, " +
                "height_cm = ?, " +
                "weight_kg = ?, " +
                "allergies = ? " +
                "WHERE patient_id = ?";

        return jdbcTemplate.update(
                sql,
                profile.getGender(),
                profile.getBloodGroup(),
                profile.getDateOfBirth(),
                profile.getAddress(),
                profile.getHeightCm(),
                profile.getWeightKg(),
                profile.getAllergies(),
                profile.getPatientId()
        );
    }

    public int deletePatientProfile(Integer patientId) {

        String sql = "UPDATE patient_profiles " +
                "SET is_active = FALSE " +
                "WHERE patient_id = ? AND is_active = TRUE";

        return jdbcTemplate.update(sql, patientId);
    }



}
