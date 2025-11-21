package com.utn.tp.Spring_productosApi.Exception;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter

public class ErrorResponse {

    private LocalDateTime timestamp;
    private Integer httpStatus;
    private String errorMessage;
    private String route;

}