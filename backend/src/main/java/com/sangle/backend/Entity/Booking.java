package com.sangle.backend.Entity;//package Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import java.time.LocalDate;
@Data
@Entity
@Table(name="bookings")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    LocalDate checkInDate;
    LocalDate checkOutDate;
    int numOfAdults;
    int numOfChildren;
    int totalNumOfGuest;
    String bookingConfirmationCode;
    //1 user co the dat nhieu phong nhung 1 phong thi chi cos 1 user
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id")
    Room room;

    public void caculatetotalNumberOfGuest()
    {
        this.totalNumOfGuest=this.numOfChildren+this.totalNumOfGuest;
    }

    public void setnumOfChildren(int numOfChildren)
    {
        this.numOfChildren=numOfChildren;
        caculatetotalNumberOfGuest();
    }
    public void setnumOfAdults(int numOfAdults)
    {
        this.numOfAdults=numOfAdults;
        caculatetotalNumberOfGuest();
    }


}