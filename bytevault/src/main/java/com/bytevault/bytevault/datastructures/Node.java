package com.bytevault.bytevault.datastructures;


import com.bytevault.bytevault.model.CacheEntry;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Node {

    private String key;

    private CacheEntry<?> value;

    private Node previous;

    private Node next;

    public Node(String key, CacheEntry<?> value) {
        this.key = key;
        this.value = value;
    }

}