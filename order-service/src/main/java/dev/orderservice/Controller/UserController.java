package dev.orderservice.Controller;

import dev.orderservice.Service.UserService;
import dev.orderservice.dto.UserRequestDto;
import dev.orderservice.dto.UserResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // --- ENDPOINTS POUR L'ADMIN (INGÉNIEUR) ---

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllClients() {
        return ResponseEntity.ok(userService.getAllClients());
    }

    @GetMapping("/search")
    public ResponseEntity<List<UserResponseDto>> searchClients(@RequestParam String query) {
        return ResponseEntity.ok(userService.searchUsersByName(query));
    }

    @GetMapping("/stats/count")
    public ResponseEntity<Long> getClientsCount() {
        return ResponseEntity.ok(userService.getTotalClientsCount());
    }

    // --- ENDPOINTS POUR LE CLIENT & LA SYNCHRONISATION ---

    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto userRequestDto) {
        return new ResponseEntity<>(userService.saveUser(userRequestDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequestDto userRequestDto) {
        return ResponseEntity.ok(userService.updateUser(id, userRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponseDto> getUserByEmail(@PathVariable String email) {
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }
}