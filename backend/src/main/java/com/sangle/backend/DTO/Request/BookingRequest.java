package com.sangle.backend.DTO.Request;//package DTO;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.sangle.backend.DTO.Reponse.RoomDTO;
import com.sangle.backend.DTO.Reponse.UserDTO;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import java.time.LocalDate;
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookingRequest {
    long id;
    @NotNull(message = "check in date is required")
    LocalDate checkInDate;
    @Future(message = "check out date must be in the future")
    LocalDate checkOutDate;
    @Min(value = 1, message = "Number of adults must not be less that 1")
    int numOfAdults;
    @Min(value = 0, message = "Number of children must not be less that 0")
    int numOfChildren;
    int totalNumOfGuest;
    String bookingConfirmationCode;
    UserDTO user;
    RoomDTO room;

    // Thêm getter methods thủ công
    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public int getNumOfAdults() {
        return numOfAdults;
    }

    public int getNumOfChildren() {
        return numOfChildren;
    }

    public UserDTO getUser() {
        return user;
    }

    public RoomDTO getRoom() {
        return room;
    }
}