package com.bytevault.bytevault.model;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CacheEntry<T> {

    private T value;

    /**
     * Expiration time in milliseconds.
     * 0 = Never expire.
     */
    @Builder.Default
    private long expirationTime = 0L;

    public boolean isExpired() {

        return expirationTime != 0 &&
                System.currentTimeMillis() >= expirationTime;

    }

}