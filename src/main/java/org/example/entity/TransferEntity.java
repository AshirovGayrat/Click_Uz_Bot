package org.example.entity;

import lombok.Getter;
import lombok.Setter;
import org.example.enums.TransferStep;

@Getter
@Setter
public class TransferEntity extends SubClass {

    private Long senderUserId;
    private Long getterUserId;


    private String senderCardNumber;

    private String getterCardNumber;

    private double amount;

    private String date;

    private TransferStep step;


}
