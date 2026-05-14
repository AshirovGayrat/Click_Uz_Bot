package org.example.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class SubClass {

    private String id = String.valueOf(UUID.randomUUID());

}
