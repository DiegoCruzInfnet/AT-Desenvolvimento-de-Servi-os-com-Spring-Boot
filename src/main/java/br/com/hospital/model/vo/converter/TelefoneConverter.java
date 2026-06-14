package br.com.hospital.model.vo.converter;

import br.com.hospital.model.vo.Telefone;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class TelefoneConverter implements AttributeConverter<Telefone, String> {

    @Override
    public String convertToDatabaseColumn(Telefone telefone) {
        return telefone == null ? null : telefone.valor();
    }

    @Override
    public Telefone convertToEntityAttribute(String valor) {
        return valor == null ? null : new Telefone(valor);
    }
}