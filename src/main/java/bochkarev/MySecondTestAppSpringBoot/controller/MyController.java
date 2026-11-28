package bochkarev.MySecondTestAppSpringBoot.controller;

import bochkarev.MySecondTestAppSpringBoot.exception.UnsupportedCodeException;
import bochkarev.MySecondTestAppSpringBoot.exception.ValidationFailedException;
import bochkarev.MySecondTestAppSpringBoot.model.Request;
import bochkarev.MySecondTestAppSpringBoot.service.ValidationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import bochkarev.MySecondTestAppSpringBoot.model.Request;
import bochkarev.MySecondTestAppSpringBoot.model.Responce;

import java.text.SimpleDateFormat;
import java.util.Date;

@RestController
public class MyController {

    private final ValidationService validationService;

    @Autowired
    public MyController(ValidationService validationService){
        this.validationService = validationService;
    }

    @PostMapping (value = "/feedback")
    public ResponseEntity<Responce> feedback(@Valid @RequestBody Request request,
                                             BindingResult bindingResult) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");

        Responce response = Responce.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(simpleDateFormat.format(new Date()))
                .code ("success")
                .errorCode("")
                .errorMessage("")
                .build();
        try{
            validationService.isValid(bindingResult);
        } catch (ValidationFailedException e) {
            response.setCode("failed");
            response.setErrorCode("ValidationException");
            response.setErrorMessage("Ошибка валидации");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } catch (UnsupportedCodeException e){
                response.setCode("failed");
                response.setErrorCode("UnsupportedCodeException");
                response.setErrorMessage("Ошибка валидации");
                return new ResponseEntity<>(response, HttpStatus.UNPROCESSABLE_CONTENT);
        } catch (Exception e){
            response.setCode("failed");
            response.setErrorCode("UnknownException");
            response.setErrorMessage("Произошла непредвиденная ошибка");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
