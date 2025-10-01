package br.senac.tads.dsw.dadospessoais.controller;

import br.senac.tads.dsw.dadospessoais.model.Publicacao;
import br.senac.tads.dsw.dadospessoais.service.PublicacaoService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/publicacoes")
public class PublicacaoController {

    private final PublicacaoService service;

    public PublicacaoController(PublicacaoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Publicacao> listar() {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<?> criar(@Valid @RequestBody Publicacao pub, BindingResult br) {
        if (br.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            for (FieldError fe : br.getFieldErrors()) {
                errors.put(fe.getField(), fe.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);
        }
        Publicacao salva = service.salvar(pub);
        return ResponseEntity.ok(salva);
    }

    // endpoint de utilidade para limpar (somente para ambiente de desenvolvimento)
    @DeleteMapping("/limpar")
    public ResponseEntity<?> limpar() {
        service.limpar();
        return ResponseEntity.ok().build();
    }
}
