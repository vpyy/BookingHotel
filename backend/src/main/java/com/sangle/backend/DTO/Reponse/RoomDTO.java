package com.sangle.backend.DTO.Reponse;//package DTO;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.sangle.backend.DTO.Request.BookingRequest;
import com.sangle.backend.Entity.Room;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoomDTO {
    long id;
    String roomType;
    BigDecimal roomPrice;
    String roomPhotoUrl;
    String roomDescription;


}