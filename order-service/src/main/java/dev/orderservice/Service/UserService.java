package dev.orderservice.Service;

import dev.orderservice.dto.UserRequestDto;
import dev.orderservice.dto.UserResponseDto;

import java.util.List;

public interface UserService {

    UserResponseDto saveUser(UserRequestDto userRequestDto);


    UserResponseDto updateUser(Long id, UserRequestDto userRequestDto);


    UserResponseDto getUserById(Long id);


    UserResponseDto getUserByEmail(String email);


    UserResponseDto getUserByPhoneNumber(String phoneNumber);

    List<UserResponseDto> getAllClients();

    List<UserResponseDto> searchUsersByName(String query);

    void deleteUser(Long id);



    long getTotalClientsCount();
}
