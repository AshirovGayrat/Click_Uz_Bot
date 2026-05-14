package org.example.service;

import org.example.entity.CardEntity;
import org.example.entity.UserCardEntity;
import org.example.enums.CardStep;
import org.example.repo.CardRepository;
import org.example.util.HashMapUtil;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;

import java.util.Optional;

public class CardService {

    private final CardRepository cardRepository = new CardRepository();

    public SendMessage addCard(SendMessage sendMessage, Message message) {
        Long id = message.getChatId();
        CardEntity card = HashMapUtil.cardHashMap.get(id);
        if (card == null) {
            CardEntity entity = new CardEntity();
            entity.setActive(true);
            entity.setCardStep(CardStep.CARD_NUMBER);
            HashMapUtil.cardHashMap.put(id, entity);
            sendMessage.setText("Enter card number");
        } else if (card.getCardStep().equals(CardStep.CARD_NUMBER)) {
            if ( cardRepository.getCardEntityByCardNumber(message.getText()) == null ) {
                sendMessage.setText("Karta raqam xato, qayta kiriting");
                return sendMessage;
            }
            card.setCardNumber( message.getText() );
            card.setCardStep(CardStep.EXPIRE_DATE);
            HashMapUtil.cardHashMap.put(id,card);
            sendMessage.setText("Amal qilish muddati");
        } else if (card.getCardStep().equals(CardStep.EXPIRE_DATE)) {
            card.setExpiryDate(message.getText());
            card.setCardStep(CardStep.CARD_NAME);
            HashMapUtil.cardHashMap.put(id,card);
            sendMessage.setText("karta nomi");
        } else if (card.getCardStep().equals(CardStep.CARD_NAME)) {
            card.setCardName(message.getText());
            card.setCardStep(CardStep.SMS_PHONE_NUMBER);
            HashMapUtil.cardHashMap.put(id,card);
            sendMessage.setText("Kartaga ulangan telefon raqamni kiriting");
        } else if (card.getCardStep().equals(CardStep.SMS_PHONE_NUMBER)) {
            card.setSmsNotificationPhoneNumber(message.getText());
            CardEntity cardEntity = cardRepository.getCardWithPhoneNumber(message.getText());
            if ( cardEntity != null ) {
                UserCardEntity userCard = new UserCardEntity();
                userCard.setUserId(String.valueOf(id));
                userCard.setCardId(cardEntity.getId());
                cardRepository.saveUserCard(userCard);
                sendMessage.setText("Karta ulandi");
            } else {
                sendMessage.setText("karta ulanmadi");
            }
            HashMapUtil.cardHashMap.remove(id);

        }

        return sendMessage;
    }

    public SendMessage showCardsByUserId(SendMessage sendMessage, Message message) {

        String cards = cardRepository.getCardsByUserId( String.valueOf(message.getChatId()) );
        sendMessage.setText(cards);

        return sendMessage;
    }
}
