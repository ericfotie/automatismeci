package dev.orderservice.Service.ServiceImpl;

import dev.orderservice.Kafka.UserProducer;
import dev.orderservice.Mapper.UserMapper;
import dev.orderservice.Model.Role;
import dev.orderservice.Model.User;
import dev.orderservice.Repository.RoleRepository;
import dev.orderservice.Repository.UserRepository;
import dev.orderservice.Service.UserService;
import dev.orderservice.dto.UserRequestDto;
import dev.orderservice.dto.UserResponseDto;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final UserProducer userProducer;

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, UserMapper userMapper, UserProducer userProducer) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userMapper = userMapper;
        this.userProducer = userProducer;
    }

    @Override
    public UserResponseDto saveUser(UserRequestDto dto) {
        log.info("Sauvegarde de l'utilisateur: {}", dto.email());
        User user = userMapper.toEntity(dto);

        // Sécurité : Si aucun rôle n'est fourni, on met "CLIENT" par défaut
        if (dto.roles() == null || dto.roles().isEmpty()) {
            Role defaultRole = roleRepository.findByRoleName("CLIENT")
                    .orElseThrow(() -> new EntityNotFoundException("Rôle CLIENT non configuré en base"));
            user.setRoles(Set.of(defaultRole));
        } else {
            Set<Role> roles = dto.roles().stream()
                    .map(roleName -> roleRepository.findByRoleName(roleName)
                            .orElseThrow(() -> new EntityNotFoundException("Rôle non trouvé : " + roleName)))
                    .collect(Collectors.toSet());
            user.setRoles(roles);
        }

        User savedUser = userRepository.save(user);
        UserResponseDto response = userMapper.toResponseDto(savedUser);

        userProducer.emitUserEvent(response, "USER_CREATED");
        return response;
    }

    @Override
    public UserResponseDto updateUser(Long id, UserRequestDto dto) {
        log.info("Mise à jour de l'utilisateur ID: {}", id);

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé avec l'ID: " + id));

        userMapper.updateUserInfo(existingUser, dto);

        if (dto.roles() != null && !dto.roles().isEmpty()) {
            Set<Role> roles = dto.roles().stream()
                    .map(roleName -> roleRepository.findByRoleName(roleName)
                            .orElseThrow(() -> new EntityNotFoundException("Rôle non trouvé : " + roleName)))
                    .collect(Collectors.toSet());
            existingUser.setRoles(roles);
        }

        User updatedUser = userRepository.save(existingUser);
        UserResponseDto response = userMapper.toResponseDto(updatedUser);

        // Notification Kafka : Mise à jour profil
        userProducer.emitUserEvent(response, "USER_UPDATED");

        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDto getUserById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toResponseDto)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDto getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(userMapper::toResponseDto)
                .orElseThrow(() -> new EntityNotFoundException("Aucun utilisateur avec l'email: " + email));
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDto getUserByPhoneNumber(String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber)
                .map(userMapper::toResponseDto)
                .orElseThrow(() -> new EntityNotFoundException("Aucun utilisateur avec le téléphone: " + phoneNumber));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDto> getAllClients() {
        log.info("Récupération de tous les clients pour l'interface admin");
        return userRepository.findAllByRoleName("CLIENT").stream()
                .map(userMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDto> searchUsersByName(String query) {
        return userRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(query, query)
                .stream()
                .map(userMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(Long id) {
        log.warn("Suppression de l'utilisateur ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Impossible de supprimer : Utilisateur non trouvé ID: " + id));

        userRepository.deleteById(id);

        // Notification Kafka : Suppression (on envoie l'ID et l'email pour nettoyage des autres services)
        userProducer.emitUserEvent(userMapper.toResponseDto(user), "USER_DELETED");
    }

    @Override
    @Transactional(readOnly = true)
    public long getTotalClientsCount() {
        return userRepository.countTotalClients();
    }
}