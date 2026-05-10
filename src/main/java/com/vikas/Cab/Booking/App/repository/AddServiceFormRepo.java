package com.vikas.Cab.Booking.App.repository;

import com.vikas.Cab.Booking.App.model.ServiceForm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddServiceFormRepo extends JpaRepository<ServiceForm,Integer> {
}
