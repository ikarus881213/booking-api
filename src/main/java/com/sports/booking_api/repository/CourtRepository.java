package com.sports.booking_api.repository;

import com.sports.booking_api.entity.Court;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourtRepository extends JpaRepository<Court, Long> {
}
