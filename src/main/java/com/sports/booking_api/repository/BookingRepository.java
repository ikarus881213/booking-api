package com.sports.booking_api.repository;

import com.sports.booking_api.entity.Booking;
import com.sports.booking_api.entity.Court;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByCourtAndStartTimeLessThanAndEndTimeGreaterThan(Court court, LocalDateTime end, LocalDateTime start);

    List<Booking> findByCourtAndStartTimeLessThanAndEndTimeGreaterThanAndIdNot(Court court, LocalDateTime end, LocalDateTime start, Long id);

}
