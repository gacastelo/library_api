package dev.gabriel.biblioteca_castelo.service;

import dev.gabriel.biblioteca_castelo.config.Config;
import dev.gabriel.biblioteca_castelo.model.emprestimo.Emprestimo;
import dev.gabriel.biblioteca_castelo.model.emprestimo.dto.EmprestimoResponseDTO;
import dev.gabriel.biblioteca_castelo.model.exemplar.Exemplar;
import dev.gabriel.biblioteca_castelo.model.user.User;
import dev.gabriel.biblioteca_castelo.model.emprestimo.dto.EmprestimoCreateDTO;
import dev.gabriel.biblioteca_castelo.model.emprestimo.dto.EmprestimoDevolucaoDTO;
import dev.gabriel.biblioteca_castelo.model.emprestimo.EmprestimoStatus;
import dev.gabriel.biblioteca_castelo.repository.EmprestimoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmprestimoService {
    private final UserService userService;
    private final ExemplarService exemplarService;
    private final EmprestimoRepository emprestimoRepository;

    public EmprestimoService(UserService userService, ExemplarService exemplarService, EmprestimoRepository emprestimoRepository) {
        this.userService = userService;
        this.exemplarService = exemplarService;
        this.emprestimoRepository = emprestimoRepository;
    }
    //POST
    @Transactional
    public ResponseEntity<EmprestimoResponseDTO> create(@NonNull EmprestimoCreateDTO dto){
        User user = userService.getById(dto.getUserId());
        Exemplar exemplar = exemplarService.emprestar(dto.getLivroId());

        if(emprestimoRepository.countEmprestimoByUserAndStatus(user, EmprestimoStatus.ATIVO) >= Config.maximoEmprestimos){
            throw new IllegalStateException("Limite de emprestimo atingido pelo usuário");
        }

        Emprestimo emprestimo = new Emprestimo(user, exemplar, dto.getDataPrevista());
        emprestimoRepository.save(emprestimo);

        return ResponseEntity.ok(new EmprestimoResponseDTO(emprestimo));
    }

    @Transactional
    public void devolver(Long id, @NonNull EmprestimoDevolucaoDTO dto){
        Emprestimo emprestimo = emprestimoRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Emprestimo não encontrado"));
        emprestimo.setDataDevolucao(dto.getDataDevolucao());
        emprestimo.setStatus(EmprestimoStatus.DEVOLVIDO);
    }

    @Transactional
    public ResponseEntity<EmprestimoResponseDTO> renovar(Long id) {
        Emprestimo emprestimo = emprestimoRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Emprestimo não encontrado"));
        if (emprestimo.getRenovacoes() < Config.maximoRenovacao){
            emprestimo.increaseRenovacoes();
            return ResponseEntity.ok(new EmprestimoResponseDTO(emprestimo));
        } else throw new IllegalStateException("Limite de renovações alcançado");
    }

    //GET
    public ResponseEntity<Page<EmprestimoResponseDTO>> get(Pageable pageable, Long userId, EmprestimoStatus status) {
        if (userId == null && status == null){
            Page<EmprestimoResponseDTO> emprestimosDTO = emprestimoRepository.findAll(pageable).map(EmprestimoResponseDTO::new);
            return ResponseEntity.ok(emprestimosDTO);
        }
        else{
            User user = userService.getById(userId);
            Page<EmprestimoResponseDTO> emprestimosDTO = emprestimoRepository.findByFiltros(user, status, pageable).map(EmprestimoResponseDTO::new);
            return ResponseEntity.ok(emprestimosDTO);
        }
    }

    @Scheduled(cron = "0 0 * * * *") // a cada hora
    @Transactional
    public void atualizarEmprestimosAtrasados() {
        List<Emprestimo> emprestimos =
                emprestimoRepository.findAtivosVencidos(LocalDateTime.now(), EmprestimoStatus.ATIVO);

        emprestimos.forEach(e -> e.setStatus(EmprestimoStatus.ATRASADO));
    }


}
