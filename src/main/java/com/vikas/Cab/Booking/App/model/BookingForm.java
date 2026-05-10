package com.vikas.Cab.Booking.App.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="bookingForm")
public class BookingForm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotEmpty(message = "name field can not be empty")
    @NotBlank(message = "name can not be blank")
    @Size(min = 2, max = 30, message = "invalid name length")
    @Pattern(regexp ="^[A-Za-z ]+$", message = "name must contain only characters")
    @Column(length = 30)
    private String name;

    @NotEmpty(message = "source field can not be empty")
    @NotBlank(message = "source can not be blank")
    @Size(min = 2, max = 100, message = "invalid source length")
    @Column(length = 100)
    private String source;

    @NotEmpty(message = "email field can not be empty")
    @NotBlank(message = "email can not be blank")
    @Size(min = 2, max = 30, message = "invalid email length")
    @Column(length = 30)
    private String email;

    @NotEmpty(message = "destination field can not be empty")
    @NotBlank(message = "destination can not be blank")
    @Size(min = 2, max = 100, message = "invalid destination length")
    @Column(length = 100)
    private String destination;

    @NotNull(message = "time field can not be empty")
    private LocalTime time;

    @NotNull(message = "date field can not be empty")
    private LocalDate date;

    @NotEmpty(message = "comfort field can not be empty")
    @Size(min = 2, max = 100, message = "invalid comfort length")
    private String comfort;

    @Min(value = 1, message = "Adults can be at least 1")
    @Max(value = 4, message = "Adults can be at most 4")
    private int adult;

    @Max(value = 3, message = "Children can be at most 3")
    private int children;

    @NotEmpty(message = "message field can not be empty")
    @NotBlank(message = "message can not be blank")
    @Size(min = 2, max = 500, message = "invalid message length")
    @Column(length = 500)
    private String message;

}
