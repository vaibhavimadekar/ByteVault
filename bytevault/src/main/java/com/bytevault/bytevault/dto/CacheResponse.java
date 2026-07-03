package com.bytevault.bytevault.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class CacheResponse {

    private String key;

    private Object value;

}