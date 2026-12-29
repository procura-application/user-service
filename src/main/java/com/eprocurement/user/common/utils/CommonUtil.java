package com.eprocurement.user.common.utils;

import com.eprocurement.user.common.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class CommonUtil {


    public static  <T> ResponseEntity<ApiResponse<T>> returnOkResponse(T t,String message){
        return ResponseEntity.ok(
                ApiResponse.<T>builder()
                        .data(t)
                        .status(HttpStatus.OK.value())
                        .message(message)
                        .build()
        );
    }
}
