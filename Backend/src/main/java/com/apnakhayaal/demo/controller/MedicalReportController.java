package com.apnakhayaal.demo.controller;

import com.apnakhayaal.demo.dto.MedicalReportDTO;
import com.apnakhayaal.demo.model.MedicalReport;
import com.apnakhayaal.demo.service.MedicalReportService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/medical-report")
public class MedicalReportController {

    @Autowired
    private MedicalReportService medicalReportService;

    @PostMapping(value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<MedicalReportDTO> uploadMedicalReport(
            @RequestParam("patientId") Integer patientId,
            @RequestParam("reportName") String reportName,
            @RequestParam(value = "reportType", required = false) String reportType,
            @RequestParam(value = "reportDate", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate reportDate,
            @RequestParam("file") MultipartFile file) {

        MedicalReportDTO response =
                medicalReportService.uploadMedicalReport(
                        patientId, reportName, reportType, reportDate, file);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/patient/{patientId}")
    public List<MedicalReportDTO> getReportsByPatientId(
            @PathVariable int patientId) {
        return medicalReportService.getReportsByPatientId(patientId);
    }

    @GetMapping("/{reportId}/patient/{patientId}")
    public MedicalReportDTO getReportById(
            @PathVariable int reportId,
            @PathVariable int patientId) {
        return medicalReportService.getReportById(reportId, patientId);
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateMedicalReport(
            @RequestBody MedicalReport report) {

        boolean updated =
                medicalReportService.updateMedicalReport(report);

        if (updated) {
            return ResponseEntity.ok("Medical report updated successfully");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Medical report not found");
    }
    @DeleteMapping("/delete/{reportId}/patient/{patientId}")
    public ResponseEntity<String> deleteMedicalReport(
            @PathVariable int reportId,
            @PathVariable int patientId) {

        boolean deleted =
                medicalReportService.deleteMedicalReport(reportId, patientId);

        if (deleted) {
            return ResponseEntity.ok("Medical report deleted successfully");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Medical report not found");
    }
}
