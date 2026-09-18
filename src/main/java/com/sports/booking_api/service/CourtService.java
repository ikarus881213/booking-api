package com.sports.booking_api.service;

import com.sports.booking_api.entity.Court;

import java.util.List;

public interface CourtService {

    Court createCourt(Court court);

    Court getCourtById(Long id);

    List<Court> getAllCourts();

    Court deactivateCourt(Long id);
    }

