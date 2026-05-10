package com.vikas.Cab.Booking.App.service;

import com.vikas.Cab.Booking.App.model.Admin;
import com.vikas.Cab.Booking.App.repository.AdminRepo;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailServiceImpl implements UserDetailsService {

    private AdminRepo adminRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    public void setAdminRepo(AdminRepo adminRepo) {
        this.adminRepo = adminRepo;
    }

    @PostConstruct
    public void init(){
        long count = adminRepo.count();

        if(count==0){
            Admin admin = new Admin();
            admin.setUsername("vikas");
            admin.setPassword(passwordEncoder.encode("vikas123"));

            adminRepo.save(admin);
        }
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

//        Select sn,username,password from admin where username=?
        Optional<Admin> byUsername = adminRepo.findByUsername(username);
        Admin admin = byUsername.orElseThrow(() -> new UsernameNotFoundException("Admin does not exists"));
        return  User.withUsername(admin.getUsername()).password(admin.getPassword()).build();
    }
}
