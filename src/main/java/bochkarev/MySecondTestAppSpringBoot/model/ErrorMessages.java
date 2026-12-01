package bochkarev.MySecondTestAppSpringBoot.model;

import com.fasterxml.jackson.annotation.JsonValue;
import org.springframework.beans.factory.annotation.Qualifier;

public enum ErrorMessages {
    EMPTY(""),
    VALIDATION("Ошибка валидации"),
    UNSUPPORTED("Неподдерживаемая ошибка"),
    UNKNOWN("Произошла непредвиденная ошибка");

    private final String description;

    ErrorMessages(String description){
        this.description = description;
    }

    @JsonValue
    public  String getName(){
        return description;
    }
}