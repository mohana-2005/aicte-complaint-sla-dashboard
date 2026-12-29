package com.aicte.complaint_dashboard.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.aicte.complaint_dashboard.entity.Complaint;
import com.aicte.complaint_dashboard.entity.StatusLog;
import com.aicte.complaint_dashboard.repository.ComplaintRepository;
import com.aicte.complaint_dashboard.repository.StatusLogRepository;

@Service
public class ComplaintService {
    private final ComplaintRepository complaintRepository;
    private final StatusLogRepository statusLogRepository;

    public ComplaintService(ComplaintRepository complaintRepository, StatusLogRepository statusLogRepository) {
        this.complaintRepository = complaintRepository;
        this.statusLogRepository = statusLogRepository;
    }

    public Complaint createComplaint(Complaint complaint) {
        complaint.setStatus("OPEN");
        complaint.setSlaDeadline(LocalDate.now().plusDays(7));
        List<Complaint> existingOpen = complaintRepository
                .findByInstitutionNameIgnoreCaseAndCategoryAndStatusNot(
                        complaint.getInstitutionName(), complaint.getCategory(), "RESOLVED");
        if (!existingOpen.isEmpty()) {
            complaint.setIsRepeat(true);
            complaint.setRepeatCount(existingOpen.size() + 1);
        } else {
            complaint.setIsRepeat(false);
            complaint.setRepeatCount(1);
        }
        Complaint saved = complaintRepository.save(complaint);
        saveLog(saved.getComplaintId(), null, "OPEN", "Complaint submitted");
        return saved;
    }

    public int runSlaEscalationCheck() {
        List<Complaint> overdueList = complaintRepository
                .findBySlaDeadlineBeforeAndStatusNotIn(LocalDate.now(), List.of("RESOLVED", "ESCALATED"));
        for (Complaint c : overdueList) {
            String oldStatus = c.getStatus();
            c.setStatus("ESCALATED");
            complaintRepository.save(c);
            saveLog(c.getComplaintId(), oldStatus, "ESCALATED", "Auto-escalated: SLA deadline breached");
        }
        return overdueList.size();
    }

    public List<Complaint> getAllComplaints(String status, Integer bureauId) {
        if (status != null && !status.isBlank()) return complaintRepository.findByStatus(status.toUpperCase());
        if (bureauId != null) return complaintRepository.findByBureauId(bureauId);
        return complaintRepository.findAll();
    }

    public Complaint assignBureau(Integer complaintId, Integer bureauId, String remarks) {
        Complaint c = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new RuntimeException("Complaint not found: " + complaintId));
        String oldStatus = c.getStatus();
        c.setBureauId(bureauId);
        c.setStatus("ASSIGNED");
        Complaint updated = complaintRepository.save(c);
        saveLog(complaintId, oldStatus, "ASSIGNED",
                remarks != null && !remarks.isBlank() ? remarks : "Assigned to bureau ID " + bureauId);
        return updated;
    }

    public Complaint updateStatus(Integer complaintId, String newStatus, String remarks) {
        Complaint c = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new RuntimeException("Complaint not found: " + complaintId));
        String oldStatus = c.getStatus();
        String upperStatus = newStatus.toUpperCase();
        c.setStatus(upperStatus);
        Complaint updated = complaintRepository.save(c);
        saveLog(complaintId, oldStatus, upperStatus,
                remarks != null && !remarks.isBlank() ? remarks : "Status updated to " + upperStatus);
        return updated;
    }

    public List<StatusLog> getComplaintLogs(Integer complaintId) {
        return statusLogRepository.findByComplaintIdOrderByUpdatedAtDesc(complaintId);
    }

    public Map<String, Object> getDashboardSummary() {
        List<Complaint> all = complaintRepository.findAll();
        long total = all.size();
        long open = all.stream().filter(c -> "OPEN".equals(c.getStatus())).count();
        long assigned = all.stream().filter(c -> "ASSIGNED".equals(c.getStatus())).count();
        long inProgress = all.stream().filter(c -> "IN_PROGRESS".equals(c.getStatus())).count();
        long escalated = all.stream().filter(c -> "ESCALATED".equals(c.getStatus())).count();
        long resolved = all.stream().filter(c -> "RESOLVED".equals(c.getStatus())).count();
        long repeats = all.stream().filter(c -> Boolean.TRUE.equals(c.getIsRepeat())).count();
        double resolutionRate = total > 0 ? Math.round((resolved * 1000.0) / total) / 10.0 : 0.0;

        Map<String, Object> summary = new HashMap<>();
        summary.put("total", total);
        summary.put("open", open);
        summary.put("assigned", assigned);
        summary.put("inProgress", inProgress);
        summary.put("escalated", escalated);
        summary.put("resolved", resolved);
        summary.put("repeatIssues", repeats);
        summary.put("resolutionRate", resolutionRate);
        return summary;
    }

    private void saveLog(Integer complaintId, String oldStatus, String newStatus, String remarks) {
        StatusLog log = new StatusLog();
        log.setComplaintId(complaintId);
        log.setOldStatus(oldStatus);
        log.setNewStatus(newStatus);
        log.setRemarks(remarks);
        statusLogRepository.save(log);
    }
}