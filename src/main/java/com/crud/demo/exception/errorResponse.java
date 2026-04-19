package com.crud.demo.exception;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.ErrorResponse;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data

public class errorResponse {

    private int status;
    private String message;
    private LocalDateTime timeStamp;

}
