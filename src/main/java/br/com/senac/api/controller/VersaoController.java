package br.com.senac.api.controller;

import br.com.senac.api.dtos.MontadoraRequestDto;
import br.com.senac.api.dtos.VersaoRequestDto;
import br.com.senac.api.entidades.Montadora;
import br.com.senac.api.entidades.Versao;
import br.com.senac.api.services.VersaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/versao")
public class VersaoController {

    private VersaoService versaoService;

    public VersaoController(VersaoService versaoService) {
        this.versaoService = versaoService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Versao>> listar() {
        return ResponseEntity.ok(versaoService.listar());
    }

    @PostMapping("/criar")
    public ResponseEntity<Versao> criar(@RequestBody VersaoRequestDto versao) {
        try {
            return ResponseEntity.ok(versaoService.criar(versao));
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
    public ResponseEntity<Versao> atualizar(@PathVariable Long id, @RequestBody VersaoRequestDto versao) {
        try {
            return ResponseEntity.ok(versaoService.atualizar(id, versao));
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
            versaoService.deletar(id);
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
