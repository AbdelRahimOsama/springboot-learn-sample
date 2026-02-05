package com.example.testapis.Config;

import com.example.testapis.controller.vm.ExceotionResponseVm;
import com.example.testapis.dto.Exception.BundleMessage;
import com.example.testapis.dto.Exception.IdMustNull;
import com.example.testapis.service.bundel.BundleTranslatorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class ExceptionHandlerConfig {

    @ExceptionHandler(IdMustNull.class)
    public ResponseEntity<ExceotionResponseVm> handelSystemException(IdMustNull e) {
        String bundleMessage = BundleTranslatorService.getBundleMessage(e.getMessage());
        return ResponseEntity.badRequest().body(new ExceotionResponseVm(List.of(bundleMessage), HttpStatus.BAD_REQUEST));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceotionResponseVm> handelSystemException(MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        List<String> errors = fieldErrors.stream().map(fieldError ->
                BundleTranslatorService.getBundleMessage(fieldError.getDefaultMessage())).collect(Collectors.toList());
        return ResponseEntity.badRequest().body(new ExceotionResponseVm(errors, HttpStatus.BAD_REQUEST));
    }

}
