package com.vikas.Cab.Booking.App.service;

import com.vikas.Cab.Booking.App.model.BookingForm;

import java.util.List;

public interface BookingFormService {
    public BookingForm saveBookingFormService(BookingForm bookingForm);

    public List<BookingForm> showAllBookings();
    public void deleteBookingById(int id);
}
