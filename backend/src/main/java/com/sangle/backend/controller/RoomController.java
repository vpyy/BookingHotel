package com.sangle.backend.controller;

import com.sangle.backend.DTO.Reponse.ApiResponse;
import com.sangle.backend.DTO.Reponse.RoomDTO;
import com.sangle.backend.DTO.Request.RoomCreateRequest;
import com.sangle.backend.DTO.Request.RoomUpdateRequest;
import com.sangle.backend.Service.RoomService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/rooms")
@FieldDefaults(level = AccessLevel.PRIVATE)
@EnableMethodSecurity
public class RoomController {
    @Autowired
    RoomService roomService;

    @PostMapping( consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    ApiResponse<RoomDTO> addNewRoom(@ModelAttribute @Valid  RoomCreateRequest request)
    {
        return ApiResponse.success("Add new room success", roomService.addNewRoom(request));

    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    ApiResponse<RoomDTO> updateRoom(@PathVariable Long id, @ModelAttribute RoomUpdateRequest request)
    {
        return ApiResponse.success("update room success", roomService.updateRoom(id,request));

    }
    @GetMapping("/types")
    ApiResponse<List<String>> getRoomTypes()
    {
        return ApiResponse.success("get room types success", roomService.getAllRoomTypes());
    }
    @GetMapping("/all")
    ApiResponse<List<RoomDTO>> getAllRoom()
    {
        return ApiResponse.success("get all rooms success", roomService.getAllRooms());
    }

    @GetMapping("room-by-id/{roomId}")
    ApiResponse<RoomDTO>getRoomById(@PathVariable long roomId)
    {
        return ApiResponse.success("get room by id success", roomService.getRoomById(roomId));

    }


    @DeleteMapping("delete/{roomId}")
    @PreAuthorize("hasRole('ADMIN')")
    ApiResponse<String>deleteRoom(@PathVariable long roomId)
    {
        roomService.deleteRoom(roomId);
        return ApiResponse.success("room has been deleted");
    }

    @GetMapping("get-room-by-date-type")
    ApiResponse<List<RoomDTO>>getVailableRoomByDateAndType(@RequestParam @DateTimeFormat (iso = DateTimeFormat.ISO.DATE)LocalDate checkInDate,
                                                           @RequestParam @DateTimeFormat (iso = DateTimeFormat.ISO.DATE)LocalDate checkOutDate ,
                                                           @RequestParam String roomType)
    {
        return ApiResponse.success("get available room by date and types success", roomService.getAvailableRoomByDateAndTypes(checkInDate,checkOutDate,roomType));
    }
    @GetMapping("all-available-rooms")
    ApiResponse<List<RoomDTO>>getVaibleRooms()
    {
        return ApiResponse.success("get avaible rooms success", roomService.getAvailableRooms());
    }












}