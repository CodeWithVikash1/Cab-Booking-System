package com.vikas.Cab.Booking.App.repository;

import com.vikas.Cab.Booking.App.model.ContactForm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactFormRepo extends JpaRepository<ContactForm,Integer> {


}
