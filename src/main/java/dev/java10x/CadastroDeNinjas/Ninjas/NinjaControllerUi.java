package dev.java10x.CadastroDeNinjas.Ninjas;

import dev.java10x.CadastroDeNinjas.exception.NinjaNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequestMapping("/ninjas/ui")
public class NinjaControllerUi {

    private final NinjaService ninjaService;

    public NinjaControllerUi(NinjaService ninjaService) {
        this.ninjaService = ninjaService;
    }

    @GetMapping("/listar")
    public String mostrarTodosOsNinjas(Model model) {
        List<NinjaDTO> ninjas = ninjaService.listarNinjas();
        model.addAttribute("ninjas", ninjas);

        return "listarNinjas";
    }

    @GetMapping("/deletar/{id}")
    public String deletarNinjaPorId(@PathVariable Long id) {
        ninjaService.deletarNinjaPorId(id);

        return "redirect:/ninjas/ui/listar";
    }

    @GetMapping("/listar/{id}")
    public String mostrarNinjaPorId(@PathVariable Long id, Model model) {
        NinjaDTO ninja = ninjaService.listarNinjaPorId(id);
        model.addAttribute("ninja", ninja);
        return "detalhesninja";
    }

    @GetMapping("/alterar/{id}")
    public String mostrarFormularioAlterar(@PathVariable Long id, Model model) {
        NinjaDTO ninja = ninjaService.listarNinjaPorId(id);
        model.addAttribute("ninja", ninja);
        return "alterarNinja";
    }

    @PostMapping("/alterar/{id}")
    public String alterarNinja(
            @PathVariable Long id,
            @ModelAttribute NinjaDTO ninjaDTO
    ) {
        ninjaService.atualizarNinja(id, ninjaDTO);

        return "redirect:/ninjas/ui/listar";
    }

    @GetMapping("/cadastrar")
    public String mostrarFormularioCadastro(Model model) {
        model.addAttribute("ninja", new NinjaDTO());
        return "cadastrarNinja";
    }

    @PostMapping("/cadastrar")
    public String cadastrarNinja(@ModelAttribute NinjaDTO ninjaDTO) {
        ninjaService.cadastrarNinja(ninjaDTO);

        return "redirect:/ninjas/ui/listar";
    }

    @ExceptionHandler(NinjaNotFoundException.class)
    public String handleNinjaNotFound() {
        return "redirect:/ninjas/ui/listar";
    }
}
