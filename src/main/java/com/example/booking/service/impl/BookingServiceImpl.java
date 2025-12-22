package com.example.booking.service.impl;

import com.example.booking.dto.BookingDTO;
import com.example.booking.repository.BookingRepository;
import com.example.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    @Override
    public BookingDTO createBooking(BookingDTO bookingDTO) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public BookingDTO getBookingById(Long id) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public List<BookingDTO> getAllBookings() {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public List<BookingDTO> getBookingsByUserId(Long userId) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public BookingDTO updateBooking(Long id, BookingDTO bookingDTO) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public void deleteBooking(Long id) {
        throw new UnsupportedOperationException("Not implemented");
    }
}
