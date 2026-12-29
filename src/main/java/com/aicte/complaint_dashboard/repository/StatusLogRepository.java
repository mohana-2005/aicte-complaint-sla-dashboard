package com.aicte.complaint_dashboard.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aicte.complaint_dashboard.entity.StatusLog;
public interface StatusLogRepository extends JpaRepository<StatusLog, Integer> {
    List<StatusLog> findByComplaintIdOrderByUpdatedAtDesc(Integer complaintId);
}