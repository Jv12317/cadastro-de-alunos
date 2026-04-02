package br.com.senai.cadastroalunos.repository;

import br.com.senai.cadastroalunos.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> {

    List<Professor> findByNomeContainingIgnoreCase(String nome);

    Optional<Professor> findByEmail(String email);

    Optional<Professor> findByCpf(String cpf);

    List<Professor> findByFormacaoContainingIgnoreCase(String formacao);

    List<Professor> findByAtivoTrue();
}
