package com.aicte.complaint_dashboard.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "complaints")
public class Complaint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "complaint_id")
    private Integer complaintId;
    @Column(name = "user_id")
    private Integer userId;
    @Column(name = "bureau_id")
    private Integer bureauId;
    @Column(name = "institution_name", nullable = false)
    private String institutionName;
    @Column(nullable = false)
    private String category;
    @Column(nullable = false)
    private String description;
    @Column(nullable = false)
    private String status = "OPEN";
    @Column(name = "sla_deadline", nullable = false)
    private LocalDate slaDeadline;
    @Column(name = "is_repeat")
    private Boolean isRepeat = false;
    @Column(name = "repeat_count")
    private Integer repeatCount = 1;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Integer getComplaintId() { return complaintId; }
    public void setComplaintId(Integer complaintId) { this.complaintId = complaintId; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getBureauId() { return bureauId; }
    public void setBureauId(Integer bureauId) { this.bureauId = bureauId; }
    public String getInstitutionName() { return institutionName; }
    public void setInstitutionName(String institutionName) { this.institutionName = institutionName; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDate getSlaDeadline() { return slaDeadline; }
    public void setSlaDeadline(LocalDate slaDeadline) { this.slaDeadline = slaDeadline; }
    public Boolean getIsRepeat() { return isRepeat; }
    public void setIsRepeat(Boolean isRepeat) { this.isRepeat = isRepeat; }
    public Integer getRepeatCount() { return repeatCount; }
    public void setRepeatCount(Integer repeatCount) { this.repeatCount = repeatCount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}