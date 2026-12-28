
package com.apnakhayaal.demo.service;

import com.apnakhayaal.demo.dto.MedicalReportDTO;
import com.apnakhayaal.demo.model.MedicalReport;
import com.apnakhayaal.demo.repository.MedicalReportRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MedicalReportService {

    @Autowired
    private MedicalReportRepository medicalReportRepository;

    @Autowired
    private MedicalReportStorageService storageService;

    private MedicalReportDTO convertToDTO(MedicalReport report) {

        MedicalReportDTO dto = new MedicalReportDTO();

        dto.setReportId(report.getReportId());
        dto.setPatientId(report.getPatientId());
        dto.setReportName(report.getReportName());
        dto.setReportType(report.getReportType());
        dto.setReportDate(report.getReportDate());
        dto.setFileName(report.getFileName());
        dto.setFileType(report.getFileType());
        dto.setFileSize(report.getFileSize());
        dto.setAiSummary(report.getAiSummary());
        dto.setIsVerified(report.getIsVerified());
        dto.setCreatedAt(report.getCreatedAt());

        return dto;
    }
    public MedicalReportDTO uploadMedicalReport(
            Integer patientId,
            String reportName,
            String reportType,
            LocalDate reportDate,
            MultipartFile file) {

        if (patientId == null || patientId <= 0) {
            throw new IllegalArgumentException(
                    "Valid patient ID is required");
        }

        if (reportName == null || reportName.isBlank()) {
            throw new IllegalArgumentException(
                    "Report name is required");
        }

        String filePath = null;

        try {
            filePath = storageService.storeFile(file);

            MedicalReport report = new MedicalReport();

            report.setPatientId(patientId);
            report.setReportName(reportName.trim());
            report.setReportType(reportType);
            report.setReportDate(reportDate);
            report.setFileName(file.getOriginalFilename());

            report.setStoredFileName(
                    Paths.get(filePath).getFileName().toString());

            report.setFilePath(filePath);
            report.setFileType(file.getContentType());
            report.setFileSize(file.getSize());
            report.setIsVerified(false);

            int reportId =
                    medicalReportRepository.saveMedicalReport(report);

            if (reportId <= 0) {
                throw new RuntimeException(
                        "Could not save medical report");
            }

            MedicalReport savedReport =
                    medicalReportRepository
                            .getReportById(reportId, patientId)
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "Uploaded report not found"));

            return convertToDTO(savedReport);

        } catch (IOException e) {

            cleanupFile(filePath);

            throw new RuntimeException(
                    "Unable to store uploaded file", e);

        } catch (RuntimeException e) {

            cleanupFile(filePath);
            throw e;
        }
    }

    private void cleanupFile(String filePath) {

        if (filePath != null) {
            try {
                storageService.deleteStoredFile(filePath);
            } catch (IOException ignored) {
                // Preserve original error.
            }
        }
    }

    public int createMedicalReport(MedicalReport report) {

        if (report.getPatientId() == null) {
            throw new IllegalArgumentException(
                    "Patient ID is required");
        }

        if (report.getReportName() == null ||
                report.getReportName().isBlank()) {
            throw new IllegalArgumentException(
                    "Report name is required");
        }

        return medicalReportRepository.saveMedicalReport(report);
    }

    public List<MedicalReportDTO> getReportsByPatientId(
            int patientId) {

        return medicalReportRepository
                .getReportsByPatientId(patientId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public MedicalReportDTO getReportById(
            int reportId, int patientId) {

        MedicalReport report = medicalReportRepository
                .getReportById(reportId, patientId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Medical report not found"));

        return convertToDTO(report);
    }
    public boolean updateMedicalReport(MedicalReport report) {

        if (report.getReportId() == null ||
                report.getPatientId() == null) {
            throw new IllegalArgumentException(
                    "Report ID and Patient ID are required");
        }

        if (report.getReportName() == null ||
                report.getReportName().isBlank()) {
            throw new IllegalArgumentException(
                    "Report name is required");
        }

        return medicalReportRepository
                .updateMedicalReport(report);
    }
    public boolean deleteMedicalReport(int reportId, int patientId) {

        MedicalReport report = medicalReportRepository
                .getReportById(reportId, patientId)
                .orElse(null);

        if (report == null) {
            return false;
        }

        boolean deleted = medicalReportRepository
                .deleteMedicalReport(reportId, patientId);

        if (deleted) {
            try {
                storageService.deleteStoredFile(report.getFilePath());
            } catch (IOException e) {
                throw new RuntimeException(
                        "Report deleted from database, but file cleanup failed", e);
            }
        }

        return deleted;
    }
}
