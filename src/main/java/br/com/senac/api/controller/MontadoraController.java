package br.com.senac.api.controller;

import br.com.senac.api.dtos.MontadoraRequestDto;
import br.com.senac.api.entidades.Montadora;
import br.com.senac.api.services.MontadoraService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/montadora")
public class MontadoraController {
    private MontadoraService montadoraService;

    public MontadoraController(MontadoraService montadoraService) {
        this.montadoraService = montadoraService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Montadora>> listar() {
        return ResponseEntity.ok(montadoraService.listar());
    }

    @PostMapping("/criar")
    public ResponseEntity<Montadora> criar(@RequestBody MontadoraRequestDto montadora) {
        try {
            return ResponseEntity.ok(montadoraService.criar(montadora));
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(null);
        } catch (Exception e) {
            return ResponseEntity
                    .internalServerError()
                    .body(null);
        }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Montadora> atualizar(@PathVariable Long id, @RequestBody MontadoraRequestDto montadora) {
        try {
            return ResponseEntity.ok(montadoraService.atualizar(id, montadora));
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(null);
        } catch (Exception e) {
            return ResponseEntity
                    .internalServerError()
                    .body(null);
        }
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            montadoraService.deletar(id);
            return ResponseEntity.ok(null);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(null);
        } catch (Exception e) {
            return ResponseEntity
                    .internalServerError()
                    .body(null);
        }
    }
}
