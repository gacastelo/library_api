package dev.gabriel.biblioteca_castelo.service;

import dev.gabriel.biblioteca_castelo.model.user.User;
import dev.gabriel.biblioteca_castelo.model.user.dto.UserCreateDTO;
import dev.gabriel.biblioteca_castelo.model.user.dto.UserPatchDTO;
import dev.gabriel.biblioteca_castelo.model.user.UserRole;
import dev.gabriel.biblioteca_castelo.model.user.UserStatus;
import dev.gabriel.biblioteca_castelo.model.user.dto.UserResponseDTO;
import dev.gabriel.biblioteca_castelo.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.SneakyThrows;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {this.userRepository = userRepository;}

    //POST
    @Transactional
    public ResponseEntity<UserResponseDTO> create(@NonNull UserCreateDTO dto) {
        if (dto.isvalid()) {
            User user = new User(dto);
            User saved_user = userRepository.save(user);
            return ResponseEntity.ok(new UserResponseDTO(saved_user));
        } else return ResponseEntity.badRequest().build();
    }

    //GET
    public User getById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
    }

    public ResponseEntity<UserResponseDTO> getDTOById(Long id){
        User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
        return ResponseEntity.ok(new UserResponseDTO(user));
    }

    public ResponseEntity<Page<UserResponseDTO>> get(Pageable pageable, UserRole role, UserStatus status) {
        if (role == null && status == null){
            return ResponseEntity.ok(userRepository.findAll(pageable).map(UserResponseDTO::new));
        }else{
            return ResponseEntity.ok(userRepository.get(role, status, pageable).map(UserResponseDTO::new));
        }

    }

    //DELETE
    @Transactional
    public void delete(Long id){
        User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
        //emprestimoService.thisUserHasEmprestimo(user)
        if(false ){
            throw new IllegalStateException("Não é possivel deletar um usuário com emprestimos ativos");
        }
        if(user.getRole() == UserRole.BIBLIOTECARIO && userRepository.countByRole(UserRole.BIBLIOTECARIO) <= 1){
            throw new IllegalStateException("Não é possivel deletar um bibliotecario quando existe apenas um");
        }
        userRepository.delete(user);
    }

    //PATCH
    @SneakyThrows
    @Transactional
    public ResponseEntity<UserResponseDTO> patch(Long id, UserPatchDTO dto) {
        User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));

        if (dto.getNome() != null){
            user.setNome(dto.getNome());
        }
        if (dto.getEmail() != null){
            user.setEmail(dto.getEmail());
        }
        if (dto.getPassword() != null){
            user.setPassword(dto.getPassword());
        }
        if (dto.getStatus() != null){
            user.setStatus(dto.getStatus());
        }

        if (dto.getRole() != null) {
            // TODO IMPLEMENTAR AUTENTICAÇÃO DEPOIS
//            if (!Helper.isBibliotecario()) {
//                throw new AccessDeniedException("Somente bibliotecários podem alterar roles");
//            }
            user.setRole(dto.getRole());
        }
        return ResponseEntity.ok(new UserResponseDTO(user));
    }

}
