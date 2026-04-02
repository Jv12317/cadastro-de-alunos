package br.com.senai.cadastroalunos.service;

import br.com.senai.cadastroalunos.model.Aluno;
import br.com.senai.cadastroalunos.repository.AlunoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public List<Aluno> listarTodos() {
        return alunoRepository.findAll();
    }

    public Optional<Aluno> buscarPorId(Long id) {
        return alunoRepository.findById(id);
    }

    public List<Aluno> buscarPorNome(String nome) {
        return alunoRepository.findByNomeContainingIgnoreCase(nome);
    }

    @Transactional
    public Aluno salvar(Aluno aluno) {
        // Verifica duplicidade de e-mail
        alunoRepository.findByEmail(aluno.getEmail())
            .ifPresent(existente -> {
                if (!existente.getId().equals(aluno.getId())) {
                    throw new RuntimeException(
                        "Já existe um aluno com o e-mail: " + aluno.getEmail());
                }
            });

        // Verifica duplicidade de CPF
        alunoRepository.findByCpf(aluno.getCpf())
            .ifPresent(existente -> {
                if (!existente.getId().equals(aluno.getId())) {
                    throw new RuntimeException(
                        "Já existe um aluno com o CPF: " + aluno.getCpf());
                }
            });

        return alunoRepository.save(aluno);
    }

    @Transactional
    public Optional<Aluno> atualizar(Long id, Aluno dadosAtualizados) {
        return alunoRepository.findById(id).map(aluno -> {
            aluno.setNome(dadosAtualizados.getNome());
            aluno.setEmail(dadosAtualizados.getEmail());
            aluno.setCpf(dadosAtualizados.getCpf());
            aluno.setDataNascimento(dadosAtualizados.getDataNascimento());
            aluno.setTurma(dadosAtualizados.getTurma());
            aluno.setCurso(dadosAtualizados.getCurso());
            aluno.setAtivo(dadosAtualizados.isAtivo());
            return alunoRepository.save(aluno);
        });
    }

    @Transactional
    public boolean excluir(Long id) {
        if (alunoRepository.existsById(id)) {
            alunoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
