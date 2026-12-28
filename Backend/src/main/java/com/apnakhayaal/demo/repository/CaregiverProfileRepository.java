
package com.apnakhayaal.demo.repository;

import com.apnakhayaal.demo.model.CaregiverProfile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CaregiverProfileRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int saveCaregiverProfile(CaregiverProfile profile) {

        String sql = "INSERT INTO caregiver_profiles " +
                "(caregiver_id, relationship, occupation, address, emergency_contact) " +
                "VALUES (?, ?, ?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                profile.getCaregiverId(),
                profile.getRelationship(),
                profile.getOccupation(),
                profile.getAddress(),
                profile.getEmergencyContact()
        );
    }
    public CaregiverProfile getCaregiverProfile(Integer caregiverId) {

        String sql = "SELECT * FROM caregiver_profiles WHERE caregiver_id = ?";

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {

            CaregiverProfile profile = new CaregiverProfile();

            profile.setCaregiverId(rs.getInt("caregiver_id"));
            profile.setRelationship(rs.getString("relationship"));
            profile.setOccupation(rs.getString("occupation"));
            profile.setAddress(rs.getString("address"));
            profile.setEmergencyContact(rs.getString("emergency_contact"));

            return profile;
        }, caregiverId);
    }
    public int updateCaregiverProfile(CaregiverProfile profile) {

        String sql = "UPDATE caregiver_profiles SET " +
                "relationship = ?, " +
                "occupation = ?, " +
                "address = ?, " +
                "emergency_contact = ? " +
                "WHERE caregiver_id = ?";

        return jdbcTemplate.update(
                sql,
                profile.getRelationship(),
                profile.getOccupation(),
                profile.getAddress(),
                profile.getEmergencyContact(),
                profile.getCaregiverId()
        );
    }
    public int deleteCaregiverProfile(Integer caregiverId) {

        String sql = "UPDATE caregiver_profiles " +
                "SET is_active = FALSE " +
                "WHERE caregiver_id = ? AND is_active = TRUE";

        return jdbcTemplate.update(sql, caregiverId);
    }
}
