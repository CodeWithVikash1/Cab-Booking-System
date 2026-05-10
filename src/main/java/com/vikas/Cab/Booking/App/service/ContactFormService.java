package com.vikas.Cab.Booking.App.service;

import com.vikas.Cab.Booking.App.model.ContactForm;

import java.util.List;

public interface ContactFormService {
    public ContactForm saveContactFromService(ContactForm contactForm);

    public List<ContactForm> showAllContacts();

    void deleteContact(int id);
}
