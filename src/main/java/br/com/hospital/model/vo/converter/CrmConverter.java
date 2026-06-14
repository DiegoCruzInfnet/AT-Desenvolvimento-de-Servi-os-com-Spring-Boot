package br.com.hospital.model.vo.converter;

import br.com.hospital.model.vo.Crm;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class CrmConverter implements AttributeConverter<Crm, String> {

    @Override
    public String convertToDatabaseColumn(Crm crm) {
        return crm == null ? null : crm.valor();
    }

    @Override
    public Crm convertToEntityAttribute(String valor) {
        return valor == null ? null : new Crm(valor);
    }
}