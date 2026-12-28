package com.apnakhayaal.demo.repository;

import com.apnakhayaal.demo.model.MedicalReport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Date;
import java.sql.Timestamp;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class MedicalReportRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<MedicalReport> rowMapper = new RowMapper<>() {
        @Override
        public MedicalReport mapRow(ResultSet rs, int rowNum)
                throws SQLException {

            MedicalReport report = new MedicalReport();

            report.setReportId(rs.getInt("report_id"));
            report.setPatientId(rs.getInt("patient_id"));
            report.setReportName(rs.getString("report_name"));
            report.setReportType(rs.getString("report_type"));

            Date reportDate = rs.getDate("report_date");
            if (reportDate != null) {
                report.setReportDate(reportDate.toLocalDate());
            }

            report.setFileName(rs.getString("file_name"));
            report.setStoredFileName(rs.getString("stored_file_name"));
            report.setFilePath(rs.getString("file_path"));
            report.setFileType(rs.getString("file_type"));
            report.setFileSize(rs.getLong("file_size"));
            report.setExtractedText(rs.getString("extracted_text"));
            report.setAiSummary(rs.getString("ai_summary"));
            report.setIsVerified(rs.getBoolean("is_verified"));

            Timestamp createdAt = rs.getTimestamp("created_at");
            if (createdAt != null) {
                report.setCreatedAt(createdAt.toLocalDateTime());
            }

            Timestamp updatedAt = rs.getTimestamp("updated_at");
            if (updatedAt != null) {
                report.setUpdatedAt(updatedAt.toLocalDateTime());
            }

            return report;
        }
    };
    public int saveMedicalReport(MedicalReport report) {

        String sql = """
                INSERT INTO medical_reports
                (patient_id, report_name, report_type, report_date,
                file_name, stored_file_name, file_path,
                file_type, file_size)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {

            PreparedStatement ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, report.getPatientId());
            ps.setString(2, report.getReportName());
            ps.setString(3, report.getReportType());

            if (report.getReportDate() != null) {
                ps.setDate(4, Date.valueOf(report.getReportDate()));
            } else {
                ps.setNull(4, java.sql.Types.DATE);
            }

            ps.setString(5, report.getFileName());
            ps.setString(6, report.getStoredFileName());
            ps.setString(7, report.getFilePath());
            ps.setString(8, report.getFileType());

            if (report.getFileSize() != null) {
                ps.setLong(9, report.getFileSize());
            } else {
                ps.setNull(9, java.sql.Types.BIGINT);
            }

            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();

        return key != null ? key.intValue() : 0;
    }
    public List<MedicalReport> getReportsByPatientId(int patientId) {

        String sql = """
                SELECT * FROM medical_reports
                WHERE patient_id = ?
                ORDER BY created_at DESC
                """;

        return jdbcTemplate.query(sql, rowMapper, patientId);
    }
    public Optional<MedicalReport> getReportById(
            int reportId, int patientId) {

        String sql = """
                SELECT * FROM medical_reports
                WHERE report_id = ? AND patient_id = ?
                """;

        List<MedicalReport> reports = jdbcTemplate.query(
                sql, rowMapper, reportId, patientId);

        return reports.stream().findFirst();
    }
    public boolean updateMedicalReport(MedicalReport report) {

        String sql = """
                UPDATE medical_reports
                SET report_name = ?,
                    report_type = ?,
                    report_date = ?
                WHERE report_id = ?
                AND patient_id = ?
                """;

        return jdbcTemplate.update(
                sql,
                report.getReportName(),
                report.getReportType(),
                report.getReportDate() != null
                        ? Date.valueOf(report.getReportDate())
                        : null,
                report.getReportId(),
                report.getPatientId()
        ) > 0;
    }
    public boolean deleteMedicalReport(
            int reportId, int patientId) {

        String sql = """
                DELETE FROM medical_reports
                WHERE report_id = ? AND patient_id = ?
                """;

        return jdbcTemplate.update(
                sql, reportId, patientId) > 0;
    }

}
