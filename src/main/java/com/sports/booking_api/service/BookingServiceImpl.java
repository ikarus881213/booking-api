package com.sports.booking_api.service;

import com.sports.booking_api.entity.Booking;
import com.sports.booking_api.entity.BookingStatus;
import com.sports.booking_api.entity.Court;
import com.sports.booking_api.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService{

    private final BookingRepository bookingRepository;
    private final CourtService courtService;


    public BookingServiceImpl(BookingRepository bookingRepository, CourtService courtService) {
        this.bookingRepository = bookingRepository;
        this.courtService = courtService;
    }

    @Override
    public Booking createBooking(Booking booking) {
        Court court = courtService.getCourtById(booking.getCourt().getId());
        List<Booking> bookingList = bookingRepository.findByCourtAndStartTimeLessThanAndEndTimeGreaterThan(court, booking.getEndTime(), booking.getStartTime());
        if (bookingList.isEmpty()){
            booking.setStatus(BookingStatus.PENDING);
            return bookingRepository.save(booking);
        } else  {
            throw new RuntimeException("Booking already exists with this schedule");
        }
    }

    @Override
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElseThrow(() -> new RuntimeException("booking not found with id " + id));
    }

    @Override
    public Booking updateBookingStatus(Long id, BookingStatus status) {
        Booking booking = getBookingById(id);
        booking.setStatus(status);
        return bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}



