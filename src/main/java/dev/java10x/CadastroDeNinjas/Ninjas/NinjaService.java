package dev.java10x.CadastroDeNinjas.Ninjas;

import dev.java10x.CadastroDeNinjas.exception.NinjaNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NinjaService {

    private final NinjaRepository ninjaRepository;
    private final NinjaMapper  ninjaMapper;

    public NinjaService(NinjaRepository ninjaRepository, NinjaMapper ninjaMapper) {
        this.ninjaRepository = ninjaRepository;
        this.ninjaMapper = ninjaMapper;
    }

    public List<NinjaDTO>  listarNinjas() {
        List<NinjaModel>  ninjas = ninjaRepository.findAll();
        return ninjas.stream()
                .map(ninjaMapper::map)
                .collect(Collectors.toList());
    }

    public NinjaDTO listarNinjaPorId(Long id){
        NinjaModel ninja = buscarNinjaPorId(id);
        return ninjaMapper.map(ninja);
    }

    public NinjaDTO cadastrarNinja(NinjaDTO ninjaDto){
        NinjaModel ninja = ninjaMapper.map(ninjaDto);
        ninja = ninjaRepository.save(ninja);
        return ninjaMapper.map(ninja);
    }

    public void deletarNinjaPorId(Long id) {
        NinjaModel ninja = buscarNinjaPorId(id);
        ninjaRepository.delete(ninja);
    }

    public NinjaDTO atualizarNinja(Long id, NinjaDTO ninjaDTO){
       NinjaModel ninjaExistente = buscarNinjaPorId(id);
       NinjaModel ninjaAtualizado = ninjaMapper.map(ninjaDTO);
       ninjaAtualizado.setId(ninjaExistente.getId());
       NinjaModel ninjaSalvo = ninjaRepository.save(ninjaAtualizado);
       return ninjaMapper.map(ninjaSalvo);
    }

    private NinjaModel buscarNinjaPorId(Long id) {
        return ninjaRepository.findById(id)
                .orElseThrow(() -> new NinjaNotFoundException(id));
    }
}
