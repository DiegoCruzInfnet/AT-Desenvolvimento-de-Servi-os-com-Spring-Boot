package br.com.hospital.model.vo;

public record Crm(String valor) {

    public Crm {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("CRM não pode ser vazio");
        }
        valor = valor.trim().toUpperCase();
        if (!valor.matches("^[0-9]{4,6}(/[A-Z]{2})?$")) {
            throw new IllegalArgumentException("CRM inválido. Formato esperado: 123456 ou 123456/SP");
        }
    }
}