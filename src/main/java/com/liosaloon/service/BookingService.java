package com.liosaloon.service;

import com.liosaloon.model.Booking;
import com.liosaloon.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }
    
    public Optional<Booking> getBooking(Long id) {
        return bookingRepository.findById(id);
    }
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public List<Booking> getBookingsByEmail(String email) {
        return bookingRepository.findByEmail(email);
    }
    
    public List<Booking> getConfirmedBookings() {
        return bookingRepository.findByStatus("CONFIRMED");
    }
    
    public Booking updateBooking(Long id, Booking bookingDetails) {
        Optional<Booking> booking = bookingRepository.findById(id);
        if (booking.isPresent()) {
            Booking existingBooking = booking.get();
            existingBooking.setName(bookingDetails.getName());
            existingBooking.setPhone(bookingDetails.getPhone());
            existingBooking.setEmail(bookingDetails.getEmail());
            existingBooking.setService(bookingDetails.getService());
            existingBooking.setDate(bookingDetails.getDate());
            existingBooking.setTime(bookingDetails.getTime());
            existingBooking.setStylist(bookingDetails.getStylist());
            existingBooking.setNotes(bookingDetails.getNotes());
            return bookingRepository.save(existingBooking);
        }
        return null;
    }
    
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
    
    public void updateBookingStatus(Long id, String status) {
        Optional<Booking> booking = bookingRepository.findById(id);
        if (booking.isPresent()) {
            Booking existingBooking = booking.get();
            existingBooking.setStatus(status);
            bookingRepository.save(existingBooking);
        }
    }
}
