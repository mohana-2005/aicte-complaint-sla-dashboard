package com.aicte.complaint_dashboard.controller;

import com.aicte.complaint_dashboard.entity.Complaint;
import com.aicte.complaint_dashboard.entity.StatusLog;
import com.aicte.complaint_dashboard.service.ComplaintService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    // 1. Submit a new complaint
    @PostMapping("/complaints")
    public Complaint createComplaint(@RequestBody Complaint complaint) {
        return complaintService.createComplaint(complaint);
    }

    // 2. Get all complaints (optional filter by status or bureauId)
    @GetMapping("/complaints")
    public List<Complaint> getAllComplaints(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Integer bureauId) {
        return complaintService.getAllComplaints(status, bureauId);
    }

    // 3. Assign complaint to a Bureau
    @PutMapping("/complaints/{id}/assign")
    public Complaint assignBureau(@PathVariable Integer id,
                                  @RequestBody Map<String, Object> body) {
        Integer bureauId = (Integer) body.get("bureauId");
        String remarks = (String) body.getOrDefault("remarks", "");
        return complaintService.assignBureau(id, bureauId, remarks);
    }

    // 4. Update complaint status
    @PutMapping("/complaints/{id}/status")
    public Complaint updateStatus(@PathVariable Integer id,
                                  @RequestBody Map<String, String> body) {
        String newStatus = body.get("status");
        String remarks = body.getOrDefault("remarks", "");
        return complaintService.updateStatus(id, newStatus, remarks);
    }

    // 5. Get status history logs for a complaint
    @GetMapping("/complaints/{id}/logs")
    public List<StatusLog> getComplaintLogs(@PathVariable Integer id) {
        return complaintService.getComplaintLogs(id);
    }

    // 6. Trigger Auto-SLA Escalation check
    @PostMapping("/complaints/escalate-overdue")
    public Map<String, Object> escalateOverdue() {
        int count = complaintService.runSlaEscalationCheck();
        return Map.of("escalatedCount", count, "message", count + " overdue complaint(s) escalated.");
    }

    // 7. Get Dashboard Summary Metrics
    @GetMapping("/dashboard/summary")
    public Map<String, Object> getDashboardSummary() {
        return complaintService.getDashboardSummary();
    }
}