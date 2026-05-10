package com.vikas.Cab.Booking.App.service;

import com.vikas.Cab.Booking.App.model.Admin;
import com.vikas.Cab.Booking.App.repository.AdminRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminCredentialServiceImpl implements AdminCredentialService{

    private AdminRepo adminRepo;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public void setAdminRepo(AdminRepo adminRepo) {
        this.adminRepo = adminRepo;
    }

    @Autowired
    public void setPasswordEncoder(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String checkAdminCredentials(String oldusername, String oldpassword) {
        Optional<Admin> byUsername = adminRepo.findByUsername(oldusername);

        if(byUsername.isPresent()){
            Admin admin = byUsername.get();
           boolean matches =  passwordEncoder.matches(oldpassword,admin.getPassword());

           if(matches){
               return "success";
           }
           else {
               return "Invalid Credentials";
           }
        }

        else{
            return "Wrong Credentials";
        }

    }

    @Override
    public String updateAdminCredentials(String oldusername, String newusername, String newpassword) {
        int updateCredentials =  adminRepo.updateAdminCredentials(oldusername, newusername, passwordEncoder.encode(newpassword));

        if(updateCredentials==1){
            return "Admin Credentials has been updated successfully";
        }
        else {
            return "Admin Credentials has not updated";
        }
    }
}
