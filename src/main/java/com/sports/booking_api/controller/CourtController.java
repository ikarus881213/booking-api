package com.sports.booking_api.controller;

import com.sports.booking_api.dto.CreateCourtRequest;
import com.sports.booking_api.entity.Court;
import com.sports.booking_api.service.CourtService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courts")
public class CourtController {

    private final CourtService courtService;
    public CourtController(CourtService courtService) {
        this.courtService = courtService;
    }

    @GetMapping
    public List<Court> getAllCourts() {
        return courtService.getAllCourts();
    }

    @PostMapping
    public Court addCourt(@Valid @RequestBody CreateCourtRequest request) {
        return courtService.createCourt(request);
    }
}

