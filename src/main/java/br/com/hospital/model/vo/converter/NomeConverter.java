package br.com.hospital.model.vo.converter;

import br.com.hospital.model.vo.Nome;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class NomeConverter implements AttributeConverter<Nome, String> {

    @Override
    public String convertToDatabaseColumn(Nome nome) {
        return nome == null ? null : nome.valor();
    }

    @Override
    public Nome convertToEntityAttribute(String valor) {
        return valor == null ? null : new Nome(valor);
    }
}