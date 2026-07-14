package com.sports.booking_api.service;

import com.sports.booking_api.entity.Court;
import com.sports.booking_api.repository.CourtRepository;
import org.springframework.stereotype.Service;

@Service
public class CourtServiceImpl implements CourtService {

    private final CourtRepository courtRepository;

    public CourtServiceImpl(CourtRepository courtRepository) {
        this.courtRepository = courtRepository;
    }

    @Override
    public Court createCourt(Court court) {
        return courtRepository.save(court);
    }
}
