package com.sports.booking_api.service;

import com.sports.booking_api.dto.CreateCourtRequest;
import com.sports.booking_api.entity.Court;

import java.util.List;

public interface CourtService {

    Court createCourt(CreateCourtRequest request);

    Court getCourtById(Long id);

    List<Court> getAllCourts();

    Court deactivateCourt(Long id);
    }

