package com.example.demo.Controllers;

import com.example.demo.Models.Pessoa;
import com.example.demo.Repositories.PessoaRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/pessoa")
public class PessoaController {
    
//    @Autowired
//    private PessoaRepository pessoaRepository;
//    
//    @GetMapping
//    public List<Pessoa> getPessoas()
//    {
//        return pessoaRepository.findAll();
//    }
//    
//    @GetMapping("/{id}")
//    public Pessoa getPessoa(@PathVariable Long id){
//        
//        try
//        {
//            return pessoaRepository.getOne(id);
//        }
//        catch(Exception e)
//        {
//            return null;
//        }
//    }
//    
//    @PostMapping
//    @ResponseStatus(HttpStatus.CREATED)
//    public Pessoa adicionar(@RequestBody Pessoa pessoa)
//    {
//        return pessoaRepository.save(pessoa);
//    }
//    
//    @DeleteMapping("/{id}")
//    public void deletePessoa(@PathVariable Long id)
//    {
//        pessoaRepository.deleteById(id);
//    }
//    
//    @PutMapping("/{id}")
//    public Pessoa updatePessoa(@RequestBody Pessoa novaPessoa, @PathVariable Long id)
//    {
//        //Pessoa p = pessoaRepository.getOne(id);
//        Pessoa p = pessoaRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pessoa não encontrada"));
//
//        p.setNome(novaPessoa.getNome());
//        return pessoaRepository.save(p);
//        
//    };
    
    private static final List<Pessoa> pessoas = new ArrayList<>();;;
    
    @PostMapping("/pessoa")
    @ResponseBody
    public Pessoa Criar (@RequestBody Pessoa p){
        pessoas.add(p);
        return p;
    }
    
    @GetMapping("/pessoas")
    @ResponseBody
    public List<Pessoa> Listar(){
        return pessoas;
    }
    
    @GetMapping("/pessoa/{nome}")
    @ResponseBody
    public Optional<Pessoa> Buscar(@PathVariable String nome){
        return pessoas.stream().filter(i -> i.getNome().equalsIgnoreCase(nome)).findFirst();
    }
    
    @PutMapping("/pessoa/{id}")
    public Pessoa substituir(@PathVariable Long id,@RequestBody Pessoa pNew) 
    {

        Pessoa pOld = pessoas.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Pessoa não encontrada"
                ));

        pNew.setId(id);

        int index = pessoas.indexOf(pOld);
        pessoas.set(index, pNew);

        return pNew;
    }

    @PatchMapping("/pessoa/{id}")
    public Pessoa patch(
            @PathVariable Long id,
            @RequestBody Pessoa pNew
    ) {

        Pessoa pOld = pessoas.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Pessoa não encontrada"
                ));

        if (pNew.getNome() != null) pOld.setNome(pNew.getNome());

        return pOld;
    }

    @DeleteMapping("/pessoa/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {

        Pessoa pOld = pessoas.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Pessoa não encontrada"
                ));

        pessoas.remove(pOld);
        
    }


}
