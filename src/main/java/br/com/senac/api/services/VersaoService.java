package br.com.senac.api.services;

import br.com.senac.api.dtos.VersaoRequestDto;
import br.com.senac.api.entidades.Modelo;
import br.com.senac.api.entidades.Versao;
import br.com.senac.api.repositorios.VersaoRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VersaoService {

    private VersaoRepositorio versaoRepositorio;

    private ModeloService modeloService;

    public VersaoService(VersaoRepositorio versaoRepositorio, ModeloService modeloService) {
        this.versaoRepositorio = versaoRepositorio;
        this.modeloService = modeloService;
    }

    public Versao criar(VersaoRequestDto versao) {

        Modelo modeloResult = modeloService.listarPorId(versao.getModeloId());

        Versao versaoPersist = this.versaoRequestDtoParaVersao(versao);

        versaoPersist.setModelo(modeloResult);

        return versaoRepositorio.save(versaoPersist);

    }

    public Versao atualizar(Long id, VersaoRequestDto versao) {

        Modelo modeloResult = modeloService.listarPorId(versao.getModeloId());

        if(versaoRepositorio.existsById(id)) {
            Versao versaoPersist = this.versaoRequestDtoParaVersao(versao);

            versaoPersist.setModelo(modeloResult);
            versaoPersist.setId(id);

            return versaoRepositorio.save(versaoPersist);
        }

        throw new RuntimeException("Versao não encontrada!");
    }

    public void deletar(Long id) {
        if(versaoRepositorio.existsById(id)) {
            versaoRepositorio.deleteById(id);

            return;
        }

        throw new RuntimeException("Versao não encontrada!");
    }

    public List<Versao> listar(){
        return versaoRepositorio.findAll();
    }

    private Versao versaoRequestDtoParaVersao(VersaoRequestDto entrada) {
        Versao saida = new Versao();
        saida.setMotor(entrada.getMotor());

        return saida;
    }
}
