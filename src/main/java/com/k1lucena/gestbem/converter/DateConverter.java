package com.k1lucena.gestbem.converter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Named;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author k1
 */
@Named
@ApplicationScoped
@FacesConverter(value = "dateConverter", managed = true)
public class DateConverter implements Converter<LocalDate>{
    
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public LocalDate getAsObject(FacesContext context, UIComponent component, String string) {
        if (string == null || string.trim().isEmpty()) {
            return null;
        }
        
        return LocalDate.parse(string, formatter);
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, LocalDate date) {
        if (date == null) {
            return "";
        }
        return date.format(formatter);
    }

}
