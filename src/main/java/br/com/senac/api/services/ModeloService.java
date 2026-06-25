package br.com.senac.api.services;

import br.com.senac.api.dtos.ModeloRequestDto;
import br.com.senac.api.entidades.Modelo;
import br.com.senac.api.entidades.Montadora;
import br.com.senac.api.repositorios.ModeloRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ModeloService {
    private ModeloRepositorio modeloRepositorio;

    private MontadoraService montadoraService;


    public ModeloService(ModeloRepositorio modeloRepositorio, MontadoraService montadoraService) {
        this.modeloRepositorio = modeloRepositorio;
        this.montadoraService = montadoraService;
    }

    public Modelo criar(ModeloRequestDto modelo) {

        Montadora montadoraResult = montadoraService.listarPorId(modelo.getMontadoraId());

        Modelo modeloPersist = this.modeloRequestDtoParaMontadora(modelo);

        modeloPersist.setMontadora(montadoraResult);

        return modeloRepositorio.save(modeloPersist);

    }

    public Modelo atualizar(Long id, ModeloRequestDto modelo) {

        Montadora montadoraResult = montadoraService.listarPorId(modelo.getMontadoraId());

        if(modeloRepositorio.existsById(id)) {
            Modelo modeloPersist = this.modeloRequestDtoParaMontadora(modelo);
            modeloPersist.setId(id);
            modeloPersist.setMontadora(montadoraResult);

            return modeloRepositorio.save(modeloPersist);
        }

        throw new RuntimeException("Modelo não encontrada!");
    }

    public void deletar(Long id) {
        if(modeloRepositorio.existsById(id)) {
            modeloRepositorio.deleteById(id);

            return;
        }

        throw new RuntimeException("Modelo não encontrada!");
    }

    public List<Modelo> listar(){
        return modeloRepositorio.findAll();
    }

    public Modelo listarPorId(Long id) {
        if(id == null || id <= 0) {
            throw new RuntimeException("Id da modelo não informado!");
        }

        Optional<Modelo> modeloResult = modeloRepositorio.findById(id);
        if(modeloResult.isPresent()) {
            return modeloResult.get();
        }

        throw new RuntimeException("Modelo não encontrada!");

    }

    private Modelo modeloRequestDtoParaMontadora(ModeloRequestDto entrada) {
        Modelo saida = new Modelo();
        saida.setNome(entrada.getNome());

        return saida;
    }
}
