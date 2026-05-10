package com.vikas.Cab.Booking.App.service;

import com.vikas.Cab.Booking.App.model.BookingForm;
import com.vikas.Cab.Booking.App.repository.BookingFormRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingFormServiceImpl implements BookingFormService{

    private BookingFormRepo bookingFormRepo;

    @Autowired
    public void setBookingFormRepo(BookingFormRepo bookingFormRepo) {
        this.bookingFormRepo = bookingFormRepo;
    }

    @Override
    public BookingForm saveBookingFormService(BookingForm bookingForm) {
        return bookingFormRepo.save(bookingForm);
    }

    @Override
    public List<BookingForm> showAllBookings() {
        return bookingFormRepo.findAll();
    }

    @Override
    public void deleteBookingById(int id) {
        bookingFormRepo.deleteById(id);
    }
}
