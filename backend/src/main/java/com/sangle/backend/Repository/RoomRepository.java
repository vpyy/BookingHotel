package com.sangle.backend.Repository;//package Repository;


import com.sangle.backend.Entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface RoomRepository extends JpaRepository<Room,Long> {

    //lay danh sach cac loai phong khac nhau k trung lap
    @Query("SELECT DISTINCT r.roomType FROM Room r")
    List<String> findDistinctRoomType();

    //lay danh sach cac phong chua duoc dat (k nam trong booking )
    @Query("SELECT r FROM Room r WHERE r.id NOT IN (SELECT b.room.id FROM Booking b)")
    List<Room> getAllAvailableRoom();

    @Query("SELECT r FROM Room r WHERE r.roomType LIKE %:roomType% AND r.id NOT IN (SELECT bk.room.id FROM Booking bk WHERE"+"(bk.checkInDate <= :checkOutDate) AND (bk.checkOutDate >= :checkInDate))")
     List<Room>findAvailableRoomByDateAndType(@Param("checkInDate") LocalDate checkInDate,@Param("checkOutDate") LocalDate checkOutDate ,@Param("roomType") String roomType);
}