package com.example.testapis.controller.vm;

import com.example.testapis.dto.Exception.BundleMessage;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class ExceotionResponseVm {

    private List<String> message;

    private HttpStatus status;

    private LocalDate date;

    public ExceotionResponseVm(List<String> message, HttpStatus status) {
        this.message = message;
        this.status = status;
        this.date = LocalDate.now();
    }
}
