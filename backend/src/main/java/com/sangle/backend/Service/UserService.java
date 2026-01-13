package com.sangle.backend.Service;


import com.sangle.backend.DTO.Reponse.BookingResponse;
import com.sangle.backend.DTO.Request.UserCreateDTO;
import com.sangle.backend.DTO.Reponse.UserDTO;
import com.sangle.backend.DTO.Request.UserUpdateDTO;
import com.sangle.backend.Entity.Booking;
import com.sangle.backend.Entity.User;
import com.sangle.backend.Enums.Role;
import com.sangle.backend.Exception.AppException;
import com.sangle.backend.Exception.ErorrCode;
import com.sangle.backend.Mapper.BookingMapper;
import com.sangle.backend.Mapper.UserMapper;
import com.sangle.backend.Repository.BookingRepository;
import com.sangle.backend.Repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@EnableMethodSecurity
public class UserService {

    UserRepository userRepository;
    BookingRepository bookingRepository;

    UserMapper userMapper;
    BookingMapper bookingMapper;

    PasswordEncoder passwordEncoder;



    public UserDTO createUser(UserCreateDTO request)
    {


        if(userRepository.existsByEmail(request.getEmail()))
        {
            throw new AppException(ErorrCode.USER_EXISTED);
        }
        User user= userMapper.toUser(request);



        user.setPassword(passwordEncoder.encode(request.getPassword()));

        HashSet<String> role=new HashSet<>();
        role.add(Role.USER.name());
        user.setRoles(role);


        //trả về response
        return userMapper.toUserResponse(userRepository.save(user));
    }
    public UserDTO updateUser(long id, UserUpdateDTO request)
    {
        User user=userRepository.findById(id)
                .orElseThrow(() -> new AppException(ErorrCode.ID_USER_NOT_FOUND));


        userMapper.updateUser(user,request);

        return userMapper.toUserResponse(userRepository.save(user));
    }

    public UserDTO myInfo()
    {
        var name  = SecurityContextHolder.getContext().getAuthentication().getName();
        User user=userRepository.findByEmail(name).orElseThrow(()-> new AppException(ErorrCode.USER_NOT_FOUND));

        return userMapper.toUserResponse(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUser(long id)
    {
        if (!userRepository.existsById(id))
            throw new AppException(ErorrCode.ID_USER_NOT_FOUND);
        userRepository.deleteById(id);

    }
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserDTO> getusers()
    {
        return userMapper.toUserResponseList(userRepository.findAll());
    }
    @PostAuthorize("returnObject.email == authentication.name")
    public UserDTO getuser(long id)
    {
        return userMapper.toUserResponse(userRepository
                .findById(id).orElseThrow(()->new AppException(ErorrCode.ID_USER_NOT_FOUND)));
    }



    public List<BookingResponse> getUserBookingHistory(long id)
    {
        if (!userRepository.existsById(id))
        {
            throw new AppException(ErorrCode.ID_USER_NOT_FOUND);
        }
        List<Booking> bookings= bookingRepository.findAllByUserId(id);
        return bookingMapper.toBookingReponseList(bookings);
    }

}