package com.vikas.Cab.Booking.App.service;


import org.springframework.stereotype.Service;


public interface AdminCredentialService {

    public String checkAdminCredentials(String oldusername, String oldpassword);

    public String updateAdminCredentials(String oldusername, String newusername, String newpassword);
}
