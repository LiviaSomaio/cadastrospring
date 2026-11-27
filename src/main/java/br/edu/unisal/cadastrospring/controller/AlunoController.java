package br.edu.unisal.cadastrospring.controller;

import br.edu.unisal.cadastrospring.domain.Aluno;
import br.edu.unisal.cadastrospring.repos.AlunoRepository;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
@RequestMapping("/api")
public class AlunoController {
    private final AlunoRepository repo;

    public AlunoController(AlunoRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/alunos")
    public List<Aluno> listar(){ return repo.findAll(); }

    @GetMapping("/alunos/{id}")   
    public Aluno listarPorId(@PathVariable Long id) {
         return repo.findById(id).orElse(new Aluno());
    }

    @PostMapping("/alunos")
    @ResponseStatus(HttpStatus.CREATED)
    public Aluno salvar(@Valid @RequestBody Aluno aluno){
        aluno.setId(null);
        return repo.save(aluno);
    }

    @PutMapping("/alunos/{id}")
    public Aluno editar(@PathVariable Long id, 
        @Valid @RequestBody Aluno aluno){
        aluno.setId(id);
        return repo.save(aluno);
    }

    @DeleteMapping("/alunos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id){
        repo.deleteById(id);
    }
}
