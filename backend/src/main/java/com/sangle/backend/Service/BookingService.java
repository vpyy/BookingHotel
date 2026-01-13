package com.sangle.backend.Service;

import com.sangle.backend.DTO.Reponse.BookingResponse;
import com.sangle.backend.DTO.Reponse.RoomDTO;
import com.sangle.backend.DTO.Reponse.UserDTO;
import com.sangle.backend.DTO.Request.BookingRequest;
import com.sangle.backend.Entity.Booking;
import com.sangle.backend.Entity.Room;
import com.sangle.backend.Entity.User;
import com.sangle.backend.Exception.AppException;
import com.sangle.backend.Exception.ErorrCode;

import com.sangle.backend.Mapper.BookingMapper;
import com.sangle.backend.Repository.BookingRepository;
import com.sangle.backend.Repository.RoomRepository;
import com.sangle.backend.Repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class BookingService {
    RoomRepository roomRepository;
    UserRepository userRepository;
    BookingRepository bookingRepository;
    BookingMapper bookingMapper;

    public BookingResponse createBooking(long roomId, long userId, BookingRequest bookingRequest)
    {
        if (bookingRequest.getCheckOutDate().isBefore(bookingRequest.getCheckInDate()))
        {
            throw new AppException(ErorrCode.INVALID_DATE_RANGE);

        }
        User user=userRepository.findById(userId).orElseThrow(()->new AppException(ErorrCode.ID_USER_NOT_FOUND));
        Room room=roomRepository.findById(roomId).orElseThrow(()->new AppException(ErorrCode.ID_ROOM_NOT_FOUND));


        boolean check= bookingRepository.existsByRoomIdAndCheckInDateBeforeAndCheckOutDateAfter(roomId,bookingRequest.getCheckInDate(),bookingRequest.getCheckOutDate());
        if (check)
        {
            throw new AppException(ErorrCode.BOOKING_EXISTED);
        }

        Booking booking=bookingMapper.toBooking(bookingRequest);
        // Gán thêm thông tin user, room và mã xác nhận
        booking.setUser(user);
        booking.setRoom(room);
        booking.setBookingConfirmationCode(UUID.randomUUID().toString());
        return bookingMapper.toBookingResponse(bookingRepository.save(booking));
    }


    public BookingResponse findByBookingConfirmationCode(String confirmationCode)
    {
        return bookingMapper.toBookingResponse(bookingRepository.findByBookingConfirmationCode(confirmationCode)
                .orElseThrow(()->new AppException(ErorrCode.NOT_FOUND_CODE)));

    }
    public List<BookingResponse>getAllBookings()
    {
        return bookingMapper.toBookingReponseList(bookingRepository.findAll());
    }

    public BookingResponse cancelBooking(long idBooking)
    {
        Booking booking= bookingRepository.findById(idBooking).orElseThrow(()->new AppException(ErorrCode.ID_BOOKING_NOT_FOUND));
        bookingRepository.deleteById(idBooking);
        return bookingMapper.toBookingResponse(booking);
    }


}