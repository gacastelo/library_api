package dev.gabriel.biblioteca_castelo.controller;

import dev.gabriel.biblioteca_castelo.model.user.dto.UserCreateDTO;
import dev.gabriel.biblioteca_castelo.model.user.dto.UserPatchDTO;
import dev.gabriel.biblioteca_castelo.model.user.UserRole;
import dev.gabriel.biblioteca_castelo.model.user.UserStatus;
import dev.gabriel.biblioteca_castelo.model.user.dto.UserResponseDTO;
import dev.gabriel.biblioteca_castelo.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }
    @PostMapping
    public ResponseEntity<UserResponseDTO> create(@RequestBody UserCreateDTO dto){
        return userService.create(dto);
    }

    @GetMapping
    public ResponseEntity<Page<UserResponseDTO>> get(
            @RequestParam(required = false) UserRole role,
            @RequestParam(required = false) UserStatus status,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer pageSize)
    {
        if (page == null || page < 0) {
            page = 0;
        }
        if (pageSize == null){
            pageSize = 10;
        }
        Pageable pageable = PageRequest.of(page, pageSize, Sort.by(Sort.Direction.ASC, "id"));

        return userService.get(pageable, role, status);
    }

    @PreAuthorize("hasRole('ROLE_BIBLIOTECARIO')")
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getById(@PathVariable Long id){
        return userService.getDTOById(id);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponseDTO> patch(@PathVariable Long id, @RequestBody UserPatchDTO dto) {
        return userService.patch(id, dto);
    }
}
