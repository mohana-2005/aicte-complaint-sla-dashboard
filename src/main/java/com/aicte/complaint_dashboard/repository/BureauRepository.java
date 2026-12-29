package com.aicte.complaint_dashboard.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.aicte.complaint_dashboard.entity.Bureau;
public interface BureauRepository extends JpaRepository<Bureau, Integer> {
}