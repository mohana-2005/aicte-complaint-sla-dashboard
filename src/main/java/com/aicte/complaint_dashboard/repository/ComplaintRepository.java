package com.aicte.complaint_dashboard.repository;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aicte.complaint_dashboard.entity.Complaint;
public interface ComplaintRepository extends JpaRepository<Complaint, Integer> {
    List<Complaint> findByInstitutionNameIgnoreCaseAndCategoryAndStatusNot(String institutionName, String category, String status);
    List<Complaint> findBySlaDeadlineBeforeAndStatusNotIn(LocalDate date, List<String> excludedStatuses);
    List<Complaint> findByStatus(String status);
    List<Complaint> findByBureauId(Integer bureauId);
}