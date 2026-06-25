package br.com.senac.api.controller;

import br.com.senac.api.dtos.ModeloRequestDto;
import br.com.senac.api.dtos.MontadoraRequestDto;
import br.com.senac.api.entidades.Modelo;
import br.com.senac.api.entidades.Montadora;
import br.com.senac.api.entidades.Versao;
import br.com.senac.api.services.ModeloService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/modelo")
public class ModeloController {

    private ModeloService modeloService;

    public ModeloController(ModeloService modeloService) {
        this.modeloService = modeloService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Modelo>> listar() {
        return ResponseEntity.ok(modeloService.listar());
    }

    @PostMapping("/criar")
    public ResponseEntity<Modelo> criar(@RequestBody ModeloRequestDto modelo) {
        try {
            return ResponseEntity.ok(modeloService.criar(modelo));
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
    public ResponseEntity<Modelo> atualizar(@PathVariable Long id, @RequestBody ModeloRequestDto modelo) {
        try {
            return ResponseEntity.ok(modeloService.atualizar(id, modelo));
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
            modeloService.deletar(id);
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
