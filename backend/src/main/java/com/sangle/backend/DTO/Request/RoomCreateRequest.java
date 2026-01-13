package com.sangle.backend.DTO.Request;

import com.sangle.backend.Entity.Booking;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomCreateRequest {
    long id;
    String roomType;
    BigDecimal roomPrice;
    MultipartFile roomPhotoUrl;
    String roomDescription;

    // Thêm getter methods thủ công
    public long getId() {
        return id;
    }

    public MultipartFile getRoomPhotoUrl() {
        return roomPhotoUrl;
    }

    public String getRoomType() {
        return roomType;
    }

    public BigDecimal getRoomPrice() {
        return roomPrice;
    }

    public String getRoomDescription() {
        return roomDescription;
    }

}