package com.sangle.backend.Service;

import com.sangle.backend.DTO.Reponse.RoomDTO;
import com.sangle.backend.DTO.Request.RoomCreateRequest;
import com.sangle.backend.DTO.Request.RoomUpdateRequest;
import com.sangle.backend.Entity.Room;
import com.sangle.backend.Exception.AppException;
import com.sangle.backend.Exception.ErorrCode;
import com.sangle.backend.Mapper.RoomMapper;
import com.sangle.backend.Repository.RoomRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class RoomService {

    RoomRepository roomRepository;
    RoomMapper roomMapper;

    @NonFinal
    @Value("${upload.path}") // Cấu hình trong `application.properties`
    protected String uploadPath;


    public RoomDTO addNewRoom(RoomCreateRequest request)
    {
        if (roomRepository.existsById(request.getId()))
        {
            throw new AppException(ErorrCode.ROOM_EXISTED);
        }
        Room room =roomMapper.toRoom(request);

        if (request.getRoomPhotoUrl()!=null && !request.getRoomPhotoUrl().isEmpty())
        {
            var fileName= saveImage(request.getRoomPhotoUrl());
            room.setRoomPhotoUrl(fileName);
        }
        return roomMapper.toRoomResponse(roomRepository.save(room));
    }




    public RoomDTO updateRoom(Long id,RoomUpdateRequest request)
    {
        Room room=roomRepository.findById(id).orElseThrow(()-> new AppException(ErorrCode.ID_ROOM_NOT_FOUND));

        roomMapper.updateRoom(room,request);

        if (request.getRoomPhotoUrl() != null && !request.getRoomPhotoUrl().isEmpty()) {
            // Xóa ảnh cũ trước khi lưu ảnh mới
            if (room.getRoomPhotoUrl() != null) {
                deleteOldImage(room.getRoomPhotoUrl());
            }
            var fileName = saveImage(request.getRoomPhotoUrl());
            room.setRoomPhotoUrl(fileName);
        }
        return  roomMapper.toRoomResponse(roomRepository.save(room));
    }



    public List<String>getAllRoomTypes()
    {
        return roomRepository.findDistinctRoomType();

    }

    public List<RoomDTO> getAllRooms() {
        return roomMapper.toRoomResponseList(roomRepository.getAllAvailableRoom());
    }

    public void deleteRoom(long idRoom)
    {
        if(!roomRepository.existsById(idRoom))
            throw new AppException(ErorrCode.ID_ROOM_NOT_FOUND);
        roomRepository.deleteById(idRoom);
    }

    public RoomDTO getRoomById(long idRoom)
    {
        return roomMapper.toRoomResponse(roomRepository.findById(idRoom)
                .orElseThrow(()-> new AppException(ErorrCode.ID_ROOM_NOT_FOUND)));
    }

    public List<RoomDTO> getAvailableRoomByDateAndTypes(LocalDate checkInDate, LocalDate checkOutDate, String roomType)
    {
        if(checkInDate ==null || checkOutDate==null)
            throw new AppException(ErorrCode.INVALID_DATE);

        if (checkInDate.isAfter(checkOutDate))
            throw new AppException(ErorrCode.INVALID_DATE_RANGE);
        return roomMapper.toRoomResponseList(roomRepository.findAvailableRoomByDateAndType(checkInDate,checkOutDate,roomType));

    }

    public List<RoomDTO> getAvailableRooms()
    {
        return roomMapper.toRoomResponseList(roomRepository.getAllAvailableRoom());
    }





    //xoa anh cu
    private void deleteOldImage(String imagePath) {
        try {
            Path filePath = Paths.get(uploadPath, imagePath);
            Files.deleteIfExists(filePath);
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi xóa ảnh cũ", e);
        }
    }


    //luu anh
    private String saveImage(MultipartFile file) {
        try {
            // Tạo thư mục nếu chưa có
            Path uploadDir = Paths.get(uploadPath);
            if (!Files.exists(uploadDir)) {
                Files.createDirectories(uploadDir);
            }

            // Định danh file lưu trữ
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = uploadDir.resolve(fileName);

            // Lưu file vào hệ thống
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return "/uploads/" + fileName; // Đường dẫn để truy cập ảnh
        } catch (Exception e) {
            throw new RuntimeException("Lỗi lưu ảnh", e);
        }
    }




}