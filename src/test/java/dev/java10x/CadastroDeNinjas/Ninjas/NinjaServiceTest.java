package dev.java10x.CadastroDeNinjas.Ninjas;

import dev.java10x.CadastroDeNinjas.exception.NinjaNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NinjaServiceTest {

    @Mock
    private NinjaRepository ninjaRepository;

    @InjectMocks
    private NinjaService ninjaService;

    private NinjaMapper ninjaMapper;

    @BeforeEach
    void setUp() {
        ninjaMapper = new NinjaMapper();
        ninjaService = new NinjaService(ninjaRepository, ninjaMapper);
    }

    @Test
    void deveListarTodosOsNinjas() {
        NinjaModel naruto = ninjaModel(1L, "Naruto", "naruto@konoha.com", 17, "Genin");
        NinjaModel sasuke = ninjaModel(2L, "Sasuke", "sasuke@konoha.com", 17, "Genin");
        when(ninjaRepository.findAll()).thenReturn(List.of(naruto, sasuke));

        List<NinjaDTO> resultado = ninjaService.listarNinjas();

        assertEquals(2, resultado.size());
        assertEquals("Naruto", resultado.getFirst().getNome());
        assertEquals("Sasuke", resultado.getLast().getNome());
        verify(ninjaRepository).findAll();
    }

    @Test
    void deveRetornarNinjaQuandoIdExistir() {
        NinjaModel ninja = ninjaModel(1L, "Naruto", "naruto@konoha.com", 17, "Genin");
        when(ninjaRepository.findById(1L)).thenReturn(Optional.of(ninja));

        NinjaDTO resultado = ninjaService.listarNinjaPorId(1L);

        assertEquals(1L, resultado.getId());
        assertEquals("Naruto", resultado.getNome());
        verify(ninjaRepository).findById(1L);
    }

    @Test
    void deveLancarExcecaoQuandoIdNaoExistir() {
        when(ninjaRepository.findById(99L)).thenReturn(Optional.empty());

        NinjaNotFoundException excecao = assertThrows(
                NinjaNotFoundException.class,
                () -> ninjaService.listarNinjaPorId(99L)
        );

        assertTrue(excecao.getMessage().contains("99"));
        verify(ninjaRepository).findById(99L);
    }

    @Test
    void deveCadastrarNinja() {
        NinjaDTO novoNinja = ninjaDTO(0L, "Naruto", "naruto@konoha.com", 17, "Genin");
        NinjaModel ninjaSalvo = ninjaModel(1L, "Naruto", "naruto@konoha.com", 17, "Genin");
        when(ninjaRepository.save(any(NinjaModel.class))).thenReturn(ninjaSalvo);

        NinjaDTO resultado = ninjaService.cadastrarNinja(novoNinja);

        assertEquals(1L, resultado.getId());
        assertEquals("Naruto", resultado.getNome());
        verify(ninjaRepository).save(any(NinjaModel.class));
    }

    @Test
    void deveAtualizarNinjaPreservandoIdExistente() {
        NinjaModel existente = ninjaModel(1L, "Naruto", "naruto@konoha.com", 17, "Genin");
        NinjaDTO dadosAtualizados = ninjaDTO(999L, "Naruto Uzumaki", "naruto@konoha.com", 18, "Chunin");
        NinjaModel ninjaSalvo = ninjaModel(1L, "Naruto Uzumaki", "naruto@konoha.com", 18, "Chunin");
        when(ninjaRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(ninjaRepository.save(any(NinjaModel.class))).thenReturn(ninjaSalvo);

        NinjaDTO resultado = ninjaService.atualizarNinja(1L, dadosAtualizados);

        assertEquals(1L, resultado.getId());
        assertEquals("Naruto Uzumaki", resultado.getNome());
        verify(ninjaRepository).save(eq(ninjaSalvo));
    }

    @Test
    void deveDeletarNinjaQuandoIdExistir() {
        NinjaModel ninja = ninjaModel(1L, "Naruto", "naruto@konoha.com", 17, "Genin");
        when(ninjaRepository.findById(1L)).thenReturn(Optional.of(ninja));

        ninjaService.deletarNinjaPorId(1L);

        verify(ninjaRepository).delete(ninja);
    }

    private NinjaModel ninjaModel(Long id, String nome, String email, int idade, String rank) {
        NinjaModel ninja = new NinjaModel();
        ninja.setId(id);
        ninja.setNome(nome);
        ninja.setEmail(email);
        ninja.setIdade(idade);
        ninja.setRank(rank);
        return ninja;
    }

    private NinjaDTO ninjaDTO(long id, String nome, String email, int idade, String rank) {
        NinjaDTO ninja = new NinjaDTO();
        ninja.setId(id);
        ninja.setNome(nome);
        ninja.setEmail(email);
        ninja.setIdade(idade);
        ninja.setRank(rank);
        return ninja;
    }
}
