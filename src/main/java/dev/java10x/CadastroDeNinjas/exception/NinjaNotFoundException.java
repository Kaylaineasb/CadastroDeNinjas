package dev.java10x.CadastroDeNinjas.exception;

public class NinjaNotFoundException extends RuntimeException {

    public NinjaNotFoundException(Long id) {
        super("Ninja com o id " + id + " não existe nos nossos registros");
    }
}
