package dev.java10x.CadastroDeNinjas.Ninjas;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Objects;

public class NinjaService {

    @Autowired
    private NinjaRepository ninjaRepository;

    public List<NinjaModel>  listarNinjas() { return ninjaRepository.findAll(); }

    public NinjaModel listarNinjaPorId(Long id){
        return ninjaRepository.findById(id).orElse(null);
    }

    public NinjaModel cadastrarNinja(NinjaModel ninja){
        return ninjaRepository.save(ninja);
    }

    public void deletarNinjaPorId(Long id) {
        ninjaRepository.deleteById(id);
    }

    public NinjaModel atualizarNinja(Long id, NinjaModel ninjaAtualizado){
        if(ninjaRepository.existsById(id)){
            ninjaAtualizado.setId(id);
            return ninjaRepository.save(ninjaAtualizado);
        }
        return null;

    }
}
