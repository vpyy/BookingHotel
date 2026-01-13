package com.sangle.backend.DTO.Reponse;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookingResponse {
    long id;
    String bookingConfirmationCode;
    LocalDate checkInDate;
    LocalDate checkOutDate;
    int numOfAdults;
    int numOfChildren;
    int totalNumOfGuest;

    UserDTO user;
    RoomDTO room;


}