package com.aicte.complaint_dashboard.controller;

import com.aicte.complaint_dashboard.entity.Bureau;
import com.aicte.complaint_dashboard.repository.BureauRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bureaus")
@CrossOrigin(origins = "*")
public class BureauController {

    private final BureauRepository bureauRepository;

    public BureauController(BureauRepository bureauRepository) {
        this.bureauRepository = bureauRepository;
    }

    @GetMapping
    public List<Bureau> getAllBureaus() {
        return bureauRepository.findAll();
    }
}