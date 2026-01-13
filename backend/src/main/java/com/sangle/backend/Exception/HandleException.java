package com.sangle.backend.Exception;

import com.sangle.backend.DTO.Reponse.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class HandleException {
    @ExceptionHandler(value = AppException.class)
    ResponseEntity<ApiResponse> handlingAppException(AppException appException)
    {
        ErorrCode erorrCode=appException.getErorrCode();
        ApiResponse apiResponse=new ApiResponse();
        apiResponse.setMessage(erorrCode.getMessage());
        apiResponse.setCode(erorrCode.getCode());

        return ResponseEntity.badRequest().body(apiResponse);

    }
}