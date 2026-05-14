package org.example.entity;

import lombok.Getter;
import lombok.Setter;
import org.example.enums.CardStep;


@Getter
@Setter
public class CardEntity {

    private String id;
    private String cardNumber;
    private String expiryDate;
    private Double balance;
    private String cardName;
    private boolean isActive;
    private String smsNotificationPhoneNumber;
    private CardStep cardStep;

}
