package br.com.hospital.model.vo;

public record Telefone(String valor) {

    public Telefone {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Telefone não pode ser vazio");
        }
        valor = valor.replaceAll("[^0-9]", "");
        if (valor.length() < 10 || valor.length() > 11) {
            throw new IllegalArgumentException("Telefone deve conter 10 ou 11 dígitos");
        }
    }
}