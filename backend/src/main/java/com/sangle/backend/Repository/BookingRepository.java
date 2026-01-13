package com.sangle.backend.Repository;//package Repository;

import com.sangle.backend.Entity.Booking;
import com.sangle.backend.Entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {
    @EntityGraph(attributePaths = {"user", "room"})
    Optional<Booking> findByBookingConfirmationCode(String confirmationCode);

    List<Booking> findAllByUserId(long id);



    @Query("SELECT COUNT(b) > 0 FROM Booking b WHERE b.room.id = :roomId " +
            "AND (:checkInDate < b.checkOutDate AND :checkOutDate > b.checkInDate)")

    boolean existsByRoomIdAndCheckInDateBeforeAndCheckOutDateAfter(@Param("roomId")long roomId,
                                                                   @Param("checkInDate")LocalDate checkInDate,
                                                                   @Param("checkOutDate")LocalDate checkOutDate);
}