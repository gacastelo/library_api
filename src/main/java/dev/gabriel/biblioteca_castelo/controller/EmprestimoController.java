package dev.gabriel.biblioteca_castelo.controller;

import dev.gabriel.biblioteca_castelo.model.emprestimo.dto.EmprestimoCreateDTO;
import dev.gabriel.biblioteca_castelo.model.emprestimo.dto.EmprestimoDevolucaoDTO;
import dev.gabriel.biblioteca_castelo.model.emprestimo.EmprestimoStatus;
import dev.gabriel.biblioteca_castelo.model.emprestimo.dto.EmprestimoResponseDTO;
import dev.gabriel.biblioteca_castelo.service.EmprestimoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {
    private final EmprestimoService emprestimoServive;

    public EmprestimoController(EmprestimoService emprestimoServive) {
        this.emprestimoServive = emprestimoServive;
    }

    @PreAuthorize("hasRole('ROLE_BIBLIOTECARIO')")
    @PostMapping
    public ResponseEntity<EmprestimoResponseDTO> post(@RequestBody EmprestimoCreateDTO dto){
        return emprestimoServive.create(dto);
    }

    @PreAuthorize("hasRole('ROLE_BIBLIOTECARIO')")
    @PostMapping("/{id}/devolucao")
    public void devolver(@PathVariable Long id, @RequestBody EmprestimoDevolucaoDTO dto){
        emprestimoServive.devolver(id, dto);
    }

    @PostMapping("/{id}/renovar")
    public ResponseEntity<EmprestimoResponseDTO> renovar(@PathVariable Long id){
        return emprestimoServive.renovar(id);
    }

    @GetMapping
    public ResponseEntity<Page<EmprestimoResponseDTO>> get(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) EmprestimoStatus status,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer pageSize)
    {
        if (page == null || page < 0) {
            page = 0;
        }
        if (pageSize == null){
            pageSize = 10;
        }
        Pageable pageable = PageRequest.of(page, pageSize);
        return emprestimoServive.get(pageable,userId,status);
    }
}
