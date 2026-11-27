package br.edu.unisal.cadastrospring.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.unisal.cadastrospring.domain.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno,Long>{

}
