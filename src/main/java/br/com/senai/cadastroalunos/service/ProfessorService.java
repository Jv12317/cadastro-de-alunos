package br.com.senai.cadastroalunos.service;

import br.com.senai.cadastroalunos.model.Professor;
import br.com.senai.cadastroalunos.repository.ProfessorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;

    public ProfessorService(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    public List<Professor> listarTodos() {
        return professorRepository.findAll();
    }

    public Optional<Professor> buscarPorId(Long id) {
        return professorRepository.findById(id);
    }

    public List<Professor> buscarPorNome(String nome) {
        return professorRepository.findByNomeContainingIgnoreCase(nome);
    }

    public List<Professor> buscarPorFormacao(String formacao) {
        return professorRepository.findByFormacaoContainingIgnoreCase(formacao);
    }

    @Transactional
    public Professor salvar(Professor professor) {
        professorRepository.findByEmail(professor.getEmail())
            .ifPresent(existente -> {
                if (!existente.getId().equals(professor.getId())) {
                    throw new RuntimeException(
                        "Já existe um professor com o e-mail: " + professor.getEmail());
                }
            });

        professorRepository.findByCpf(professor.getCpf())
            .ifPresent(existente -> {
                if (!existente.getId().equals(professor.getId())) {
                    throw new RuntimeException(
                        "Já existe um professor com o CPF: " + professor.getCpf());
                }
            });

        return professorRepository.save(professor);
    }

    @Transactional
    public Optional<Professor> atualizar(Long id, Professor dadosAtualizados) {
        return professorRepository.findById(id).map(professor -> {
            professor.setNome(dadosAtualizados.getNome());
            professor.setEmail(dadosAtualizados.getEmail());
            professor.setCpf(dadosAtualizados.getCpf());
            professor.setDataNascimento(dadosAtualizados.getDataNascimento());
            professor.setFormacao(dadosAtualizados.getFormacao());
            professor.setMaterias(dadosAtualizados.getMaterias());
            professor.setAtivo(dadosAtualizados.isAtivo());
            return professorRepository.save(professor);
        });
    }

    @Transactional
    public boolean excluir(Long id) {
        if (professorRepository.existsById(id)) {
            professorRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
