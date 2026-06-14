package br.com.hospital.model.vo;

public record Cpf(String valor) {

    public Cpf {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("CPF não pode ser vazio");
        }
        valor = valor.replaceAll("[^0-9]", "");
        if (valor.length() != 11) {
            throw new IllegalArgumentException("CPF deve conter 11 dígitos");
        }
    }
}