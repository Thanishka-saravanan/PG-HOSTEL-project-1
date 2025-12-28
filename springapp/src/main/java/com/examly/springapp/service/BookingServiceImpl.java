package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.exception.InvalidBookingException;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Booking;
import com.examly.springapp.repository.BookingRepo;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepo bookingRepository;

    public BookingServiceImpl(BookingRepo bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    public Booking createBooking(Booking booking) {
        if (booking.getCheckInDate().isAfter(booking.getCheckOutDate())) {
        throw new InvalidBookingException("Check-in date must be before check-out date");
    }

        return bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Override
    public Booking getBookingById(int bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));
    }

    @Override
    public Booking updateBooking(int bookingId, Booking booking) {
        Booking existingBooking = bookingRepository.findById(bookingId)
        .orElseThrow(() ->
            new ResourceNotFoundException("Booking not found with id: " + bookingId)
        );

        existingBooking.setRoomId(booking.getRoomId());
        existingBooking.setGuestId(booking.getGuestId());
        existingBooking.setCheckInDate(booking.getCheckInDate());
        existingBooking.setCheckOutDate(booking.getCheckOutDate());

        return bookingRepository.save(existingBooking);
    }

    @Override
    public void deleteBooking(int bookingId) {
        if (!bookingRepository.existsById(bookingId)) {
        throw new ResourceNotFoundException(
            "Booking not found with id: " + bookingId
        );
    }
        bookingRepository.deleteById(bookingId);
    }
}