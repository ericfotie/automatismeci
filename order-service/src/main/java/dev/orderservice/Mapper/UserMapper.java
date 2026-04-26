package dev.orderservice.Mapper;

import dev.orderservice.Model.Role;
import dev.orderservice.Model.User;
import dev.orderservice.dto.UserRequestDto;
import dev.orderservice.dto.UserResponseDto;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserMapper {


    public UserResponseDto toResponseDto(User user) {
        if (user == null) return null;

        return new UserResponseDto(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getRoles().stream()
                        .map(Role::getRoleName)
                        .collect(Collectors.toSet())
        );
    }

    public User toEntity(UserRequestDto dto) {
        if (dto == null) return null;

        return User.builder()
                .id(dto.id()) // Important en microservices : on garde l'ID de l'Auth-Service
                .firstName(dto.firstName())
                .lastName(dto.lastName())
                .email(dto.email())
                .phoneNumber(dto.phoneNumber())
                .build();
    }


    public void updateUserInfo(User user, UserRequestDto dto) {
        if (dto == null || user == null) return;

        if (dto.firstName() != null) user.setFirstName(dto.firstName());
        if (dto.lastName() != null) user.setLastName(dto.lastName());
        if (dto.email() != null) user.setEmail(dto.email());
        if (dto.phoneNumber() != null) user.setPhoneNumber(dto.phoneNumber());


    }
}