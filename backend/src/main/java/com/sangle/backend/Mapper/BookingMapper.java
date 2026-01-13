package com.sangle.backend.Mapper;

import com.sangle.backend.DTO.Reponse.BookingResponse;
import com.sangle.backend.DTO.Request.BookingRequest;
import com.sangle.backend.Entity.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookingMapper {
    Booking toBooking (BookingRequest request);

//    @Mappings({
//            @Mapping(source = "bookingConfirmationCode", target = "bookingConfirmationCode")
//    })
    @Mapping(source = "user", target = "user")
    @Mapping(source = "room", target = "room")
    BookingResponse toBookingResponse(Booking booking);

    List<BookingResponse> toBookingReponseList(List<Booking> bookings);
}