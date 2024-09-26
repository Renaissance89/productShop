package com.ak.product_review.response;

import com.ak.product_review.dto.UserDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Data
public class ApiResponse {
    private String message;
    private Object data;

}
