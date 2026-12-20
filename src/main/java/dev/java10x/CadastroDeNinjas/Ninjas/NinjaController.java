package dev.java10x.CadastroDeNinjas.Ninjas;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ninjas")
@Tag(name = "Ninjas", description = "Endpoints para gerenciamento dos ninjas")
public class NinjaController {

    private final NinjaService ninjaService;

    public NinjaController(NinjaService ninjaService) {
        this.ninjaService = ninjaService;
    }

    @PostMapping("/criar")
    @Operation(
            summary = "Cria um novo ninja",
            description = "Recebe os dados de um ninja e o salva no banco de dados."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Ninja criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos para criação do ninja")
    })
    public ResponseEntity<String> criarNinja(
            @RequestBody NinjaDTO ninja
    ) {
        NinjaDTO ninjaDto = ninjaService.cadastrarNinja(ninja);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Ninja criado com sucesso: " + ninjaDto);
    }

    @GetMapping("/listar")
    @Operation(
            summary = "Lista todos os ninjas",
            description = "Retorna uma lista com todos os ninjas cadastrados."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ninjas listados com sucesso")
    })
    public ResponseEntity<List<NinjaDTO>> mostrarTodosOsNinjas() {
        List<NinjaDTO> ninjas = ninjaService.listarNinjas();

        return ResponseEntity.ok(ninjas);
    }

    @GetMapping("/listar/{id}")
    @Operation(
            summary = "Busca um ninja por ID",
            description = "Retorna os dados de um ninja a partir do ID informado."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ninja encontrado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Ninja não encontrado")
    })
    public ResponseEntity<String> mostrarNinjaPorId(
            @Parameter(description = "ID do ninja", example = "1")
            @PathVariable Long id
    ) {
        NinjaDTO ninja = ninjaService.listarNinjaPorId(id);

        if (ninja != null) {
            return ResponseEntity.ok(ninja.toString());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Ninja com o id " + id + " não existe nos nossos registros");
    }

    @PutMapping("/atualizar/{id}")
    @Operation(
            summary = "Atualiza um ninja por ID",
            description = "Atualiza os dados de um ninja existente."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ninja alterado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Ninja não encontrado")
    })
    public ResponseEntity<String> atualizarNinja(
            @Parameter(description = "ID do ninja a ser atualizado", example = "1")
            @PathVariable Long id,

            @Parameter(description = "Novos dados do ninja")
            @RequestBody NinjaDTO ninjaAtualizado
    ) {
        NinjaDTO ninja = ninjaService.atualizarNinja(id, ninjaAtualizado);

        if (ninja != null) {
            return ResponseEntity.ok(ninja.toString());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Ninja com o id " + id + " não existe nos nossos registros");
    }

    @DeleteMapping("/deletar/{id}")
    @Operation(
            summary = "Deleta um ninja por ID",
            description = "Remove do banco de dados o ninja correspondente ao ID informado."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ninja deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Ninja não encontrado")
    })
    public ResponseEntity<String> deletarNinjaPorId(
            @Parameter(description = "ID do ninja a ser deletado", example = "1")
            @PathVariable Long id
    ) {
        if (ninjaService.listarNinjaPorId(id) != null) {
            ninjaService.deletarNinjaPorId(id);

            return ResponseEntity.ok("Ninja deletado com sucesso");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Ninja com o id " + id + " não encontrado");
    }
}