package dev.java10x.CadastroDeNinjas.Ninjas;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

public class NinjaService {

    @Autowired
    private NinjaRepository ninjaRepository;

    public List<NinjaModel>  listarNinjas() {
        return ninjaRepository.findAll();
    }

    public NinjaModel listarNinjaPorId(Long id){
        return ninjaRepository.findById(id).orElse(null);
    }

    public NinjaModel cadastrarNinja(NinjaModel ninja){
        return ninjaRepository.save(ninja);
    }

    public void deletarNinjaPorId(Long id) {
        ninjaRepository.deleteById(id);
    }
}
