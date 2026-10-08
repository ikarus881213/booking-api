package com.sports.booking_api.service;

import com.sports.booking_api.entity.Booking;
import com.sports.booking_api.entity.BookingStatus;

import java.util.List;

public interface BookingService {

    Booking createBooking(Booking booking);

    Booking getBookingById(Long id);

    Booking updateBookingStatus(Long id, BookingStatus status);

    List<Booking> getAllBookings();
}
