package com.vikas.Cab.Booking.App.service;

import com.vikas.Cab.Booking.App.model.ContactForm;
import com.vikas.Cab.Booking.App.repository.AdminRepo;
import com.vikas.Cab.Booking.App.repository.ContactFormRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactFormServiceImpl implements ContactFormService {

    private ContactFormRepo contactFormRepo;

    @Autowired
    public void setContactFormRepo(ContactFormRepo contactFormRepo){
        this.contactFormRepo = contactFormRepo;
    }
    @Override
    public ContactForm saveContactFromService(ContactForm contactForm) {
        return contactFormRepo.save(contactForm);

    }

    @Override
    public List<ContactForm> showAllContacts() {
        return contactFormRepo.findAll();
    }

    @Override
    public void deleteContact(int id) {
        contactFormRepo.deleteById(id);
    }
}
