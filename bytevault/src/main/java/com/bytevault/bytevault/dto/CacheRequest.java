package com.bytevault.bytevault.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CacheRequest {

    @NotBlank(message = "Key cannot be blank")
    private String key;

    private Object value;

    /**
     * Time to live in seconds.
     * 0 = Never expire.
     */
    @Min(value = 0, message = "TTL cannot be negative")
    private long ttlSeconds;

}