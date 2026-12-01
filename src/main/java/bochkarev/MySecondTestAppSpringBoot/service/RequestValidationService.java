package bochkarev.MySecondTestAppSpringBoot.service;

import bochkarev.MySecondTestAppSpringBoot.exception.UnsupportedCodeException;
import bochkarev.MySecondTestAppSpringBoot.exception.ValidationFailedException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

@Slf4j
@Service
public class RequestValidationService implements ValidationService {

    @Override
    public void isValid(BindingResult bindingResult) throws Exception {
        log.info("Валидация Request");
        if ("123".equals(bindingResult.getFieldValue("uid"))) {
            log.error("Валидация Request завершилась ошибкой - uid 123");
            throw new
                    UnsupportedCodeException(bindingResult.getFieldError().toString());

        } else if (bindingResult.hasErrors()) {
            log.error("Валидация Request завершилась ошибкой");
            throw new
                    ValidationFailedException(bindingResult.getFieldError().toString());
        }else {
            log.info("Валидация Request прошла успешно");
        }
    }
}
