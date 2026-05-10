package com.vikas.Cab.Booking.App.repository;

import com.vikas.Cab.Booking.App.model.Admin;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepo extends JpaRepository<Admin,Integer> {

    Optional<Admin> findByUsername(String username);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Transactional
    @Query(value = "update admin set username=:newusername, password=:newpassword where username=:oldusername", nativeQuery = true)

    public int updateAdminCredentials(@Param("oldusername") String oldusername,@Param("newusername") String newusername, @Param("newpassword") String newpassword);
}

