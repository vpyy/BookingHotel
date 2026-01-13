package com.sangle.backend.controller;

import com.sangle.backend.DTO.Reponse.ApiResponse;
import com.sangle.backend.DTO.Reponse.BookingResponse;
import com.sangle.backend.DTO.Request.BookingRequest;
import com.sangle.backend.Service.BookingService;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
@FieldDefaults(level = AccessLevel.PRIVATE)
@EnableMethodSecurity
public class BookingController {
    @Autowired
    BookingService bookingService;

    @PostMapping("/booking-room/{roomId}/{userId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    ApiResponse<BookingResponse> saveBookings(@PathVariable Long roomId,
                                              @PathVariable Long userId,
                                              @RequestBody BookingRequest bookingRequest)
    {
        return ApiResponse.success("save booking success", bookingService.createBooking(roomId,userId,bookingRequest));

    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    ApiResponse<List<BookingResponse>> getAllBookings()
    {
        return ApiResponse.success("get all Bookings success", bookingService.getAllBookings());

    }

    @DeleteMapping("cancel/{idBooking}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    ApiResponse<String> cancelBooking(@PathVariable long idBooking)
    {
        bookingService.cancelBooking(idBooking);
        return ApiResponse.success("cancel booking success");
    }


    @GetMapping("get-by-confirmation-code/{confirmationCode}")
    ApiResponse<BookingResponse> findByBookingConfirmationCode(@PathVariable String confirmationCode)
    {
        return ApiResponse.success("get by confirmation code success", bookingService.findByBookingConfirmationCode(confirmationCode));

    }
}