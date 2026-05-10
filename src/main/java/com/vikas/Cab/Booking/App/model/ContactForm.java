package com.vikas.Cab.Booking.App.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "contactForm")
public class ContactForm {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotEmpty(message = "Name cannot be Empty")
    @Size(min = 2,max = 30, message = "Invalid name size")
    @Column(length = 30)
    private String name;

    @NotEmpty(message = "Email cannot be Empty")
    @Size(min=5,max = 50,message = "Invalid Email Size")
    @Column(length = 50)
    private String email;

    @NotNull(message = "Phone number cannot be Empty")
    @Min(value = 1000000000, message = "Phone number must be at least 10 digits")
    @Max(value=9999999999L, message = "Phone number must be at most 10 digits")
    @Column(length = 10)
    private Long phone;

    @NotEmpty(message = "Message cannot be Empty")
    @Size(min=3,max = 500,message = "Invalid Message Size")
    @Column(length = 500)
    private String message;
}
