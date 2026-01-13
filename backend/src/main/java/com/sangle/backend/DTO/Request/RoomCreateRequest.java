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

}