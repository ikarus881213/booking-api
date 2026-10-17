package com.sports.booking_api.service;

import com.sports.booking_api.dto.CreateCourtRequest;
import com.sports.booking_api.entity.Court;
import com.sports.booking_api.repository.CourtRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourtServiceImpl implements CourtService {

    private final CourtRepository courtRepository;

    public CourtServiceImpl(CourtRepository courtRepository) {
        this.courtRepository = courtRepository;
    }

    @Override
    public Court createCourt(CreateCourtRequest request) {
        Court court = new Court();
        court.setName(request.getName());
        court.setSportType(request.getSportType());
        court.setPricePerHour(request.getPricePerHour());
        return courtRepository.save(court);
    }

    @Override
    public Court getCourtById(Long id) {
        return courtRepository.findById(id).orElseThrow(() -> new RuntimeException("court not found with id " + id));
    }

    @Override
    public List<Court> getAllCourts() {
        return courtRepository.findAll();
    }

    @Override
    public Court deactivateCourt(Long id) {
        Court court = getCourtById(id);
        court.setIsActive(false);
        return courtRepository.save(court);
    }
}
