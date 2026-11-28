package bochkarev.MySecondTestAppSpringBoot.service;

import bochkarev.MySecondTestAppSpringBoot.exception.UnsupportedCodeException;
import bochkarev.MySecondTestAppSpringBoot.exception.ValidationFailedException;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;


@Service
public class RequestValidationService implements ValidationService {

    @Override
    public void isValid(BindingResult bindingResult) throws Exception {

        if ("123".equals(bindingResult.getFieldValue("uid"))) {
            throw new
                    UnsupportedCodeException(bindingResult.getFieldError().toString());

        } else if (bindingResult.hasErrors()) {
            throw new
                    ValidationFailedException(bindingResult.getFieldError().toString());
        }
    }
}
