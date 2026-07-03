package com.bytevault.bytevault.controller;

import com.bytevault.bytevault.dto.CacheRequest;
import com.bytevault.bytevault.dto.CacheResponse;
import com.bytevault.bytevault.model.CacheEntry;
import com.bytevault.bytevault.service.CacheService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cache")
public class CacheController {

    private final CacheService cacheService;

    public CacheController(CacheService cacheService) {
        this.cacheService = cacheService;
    }

    /**
     * SET
     */
    @PostMapping
    public ResponseEntity<Void> set(
            @Valid @RequestBody CacheRequest request) {

        cacheService.set(
                request.getKey(),
                request.getValue(),
                request.getTtlSeconds()
        );

        return ResponseEntity.status(HttpStatus.CREATED).build();

    }

    /**
     * GET
     */
    @GetMapping("/{key}")
    public ResponseEntity<CacheResponse> get(@PathVariable String key) {

        CacheEntry<?> entry = cacheService.get(key);

        CacheResponse response = CacheResponse.builder()
                .key(key)
                .value(entry.getValue())
                .build();

        return ResponseEntity.ok(response);
    }

    /**
     * DELETE
     */
    @DeleteMapping("/{key}")
    public ResponseEntity<Void> delete(@PathVariable String key) {

        cacheService.delete(key);

        return ResponseEntity.noContent().build();
    }

    /**
     * EXISTS
     */
    @GetMapping("/exists/{key}")
    public ResponseEntity<Boolean> exists(@PathVariable String key) {

        return ResponseEntity.ok(
                cacheService.exists(key)
        );
    }

    /**
     * CLEAR
     */
    @DeleteMapping
    public ResponseEntity<Void> clear() {

        cacheService.clear();

        return ResponseEntity.noContent().build();
    }

    /**
     * SIZE
     */
    @GetMapping("/size")
    public ResponseEntity<Integer> size() {

        return ResponseEntity.ok(
                cacheService.size()
        );
    }

}