package br.com.senai.cadastroalunos.repository;

import br.com.senai.cadastroalunos.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    List<Aluno> findByNomeContainingIgnoreCase(String nome);

    Optional<Aluno> findByEmail(String email);

    Optional<Aluno> findByCpf(String cpf);

    List<Aluno> findByTurmaOrderByNomeAsc(String turma);

    List<Aluno> findByAtivoTrue();
}
