package com.sangle.backend.Mapper;

import com.sangle.backend.DTO.Reponse.RoomDTO;
import com.sangle.backend.DTO.Request.RoomCreateRequest;
import com.sangle.backend.DTO.Request.RoomUpdateRequest;
import com.sangle.backend.Entity.Room;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoomMapper {
    // Chuyển từ RoomCreateDTO sang Room Entity
    @Mapping(target = "roomPhotoUrl", ignore = true)
    Room toRoom(RoomCreateRequest request);

    // Cập nhật Room từ RoomUpdateDTO
    @Mapping(target = "roomPhotoUrl", ignore = true)
    void updateRoom(@MappingTarget Room room, RoomUpdateRequest request);

    // Chuyển từ Room Entity sang RoomDTO (để trả về client)
    RoomDTO toRoomResponse(Room room);

    // Chuyển từ List<Room> sang List<RoomDTO> (DÙNG CHO DANH SÁCH PHÒNG)
    List<RoomDTO> toRoomResponseList(List<Room> rooms);
}