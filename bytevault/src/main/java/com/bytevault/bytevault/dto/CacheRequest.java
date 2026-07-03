package com.bytevault.bytevault.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CacheRequest {

    @NotBlank(message = "Key cannot be blank")
    private String key;

    private Object value;

}