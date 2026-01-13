package com.sangle.backend.DTO.Reponse;//package DTO;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.sangle.backend.DTO.Request.BookingRequest;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Response {
    int statusCode;
    String message;
    String token;
    String role;
    String expirationTime;
    String bookingConfirmationCode;
    UserDTO user;
    RoomDTO room;
    BookingRequest bookingDTO;
    List<UserDTO> userList;
    List<RoomDTO> roomList;
    List<BookingRequest> bookingList;
}