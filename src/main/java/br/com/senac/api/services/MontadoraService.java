package br.com.senac.api.services;

import br.com.senac.api.dtos.MontadoraRequestDto;
import br.com.senac.api.entidades.Montadora;
import br.com.senac.api.repositorios.MontadoraRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MontadoraService {
    private MontadoraRepositorio montadoraRepositorio;

    public MontadoraService(MontadoraRepositorio montadoraRepositorio) {
        this.montadoraRepositorio = montadoraRepositorio;
    }

    public Montadora criar(MontadoraRequestDto montadora) {

        Montadora montadoraPersist = this.montadoraRequestDtoParaModelo(montadora);

        return montadoraRepositorio.save(montadoraPersist);

    }

    public Montadora atualizar(Long id, MontadoraRequestDto montadora) {


        if(montadoraRepositorio.existsById(id)) {
            Montadora montadoraPersist = this.montadoraRequestDtoParaModelo(montadora);
            montadoraPersist.setId(id);

            return montadoraRepositorio.save(montadoraPersist);
        }

        throw new RuntimeException("Montadora não encontrada!");
    }

    public void deletar(Long id) {
        if(montadoraRepositorio.existsById(id)) {
            montadoraRepositorio.deleteById(id);

            return;
        }

        throw new RuntimeException("Montadora não encontrada!");
    }

    public List<Montadora> listar(){
        return montadoraRepositorio.findAll();
    }

    public Montadora listarPorId(Long id) {
        if(id == null || id <= 0) {
            throw new RuntimeException("Id da montadora não informado!");
        }

        Optional<Montadora> montadoraResult = montadoraRepositorio.findById(id);
        if(montadoraResult.isPresent()) {
            return montadoraResult.get();
        }

        throw new RuntimeException("Montadora não encontrada!");

    }

    private Montadora montadoraRequestDtoParaModelo(MontadoraRequestDto entrada) {
        Montadora saida = new Montadora();
        saida.setNome(entrada.getNome());

        return saida;
    }
}
