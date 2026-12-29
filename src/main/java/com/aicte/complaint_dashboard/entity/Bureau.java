package com.aicte.complaint_dashboard.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bureaus")
public class Bureau {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bureau_id")
    private Integer bureauId;
    @Column(name = "bureau_name", nullable = false, unique = true)
    private String bureauName;

    public Integer getBureauId() { return bureauId; }
    public void setBureauId(Integer bureauId) { this.bureauId = bureauId; }
    public String getBureauName() { return bureauName; }
    public void setBureauName(String bureauName) { this.bureauName = bureauName; }
}