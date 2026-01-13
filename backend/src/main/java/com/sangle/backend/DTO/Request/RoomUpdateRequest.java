package com.sangle.backend.DTO.Request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomUpdateRequest {
    String roomType;
    BigDecimal roomPrice;
    MultipartFile roomPhotoUrl;
    String roomDescription;

    // Thêm getter methods thủ công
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