package br.com.hospital.model.vo;

public record Nome(String valor) {

    public Nome {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        valor = valor.trim();
        if (valor.length() < 2) {
            throw new IllegalArgumentException("Nome deve ter ao menos 2 caracteres");
        }
        if (!valor.matches("^[\\p{L} ]+$")) {
            throw new IllegalArgumentException("Nome não pode conter números ou caracteres especiais");
        }
    }
}