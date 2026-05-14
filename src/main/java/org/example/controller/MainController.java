package org.example.controller;

import org.example.entity.CardEntity;
import org.example.entity.UserEntity;
import org.example.service.CardService;
import org.example.service.TransferService;
import org.example.service.UserService;
import org.example.util.HashMapUtil;
import org.example.util.KeyboardButtonUtil;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;

public class MainController {

    private final UserService userService = new UserService();
    private final TransferService transferService = new TransferService();
    private final CardService cardService = new CardService();

    public SendMessage messageHandler(Message message) {
        Long id = message.getChatId();
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(id);
        String text = message.getText();

        UserEntity userEntity = HashMapUtil.registerHashMap.get(id);
        CardEntity cardEntity = HashMapUtil.cardHashMap.get(id);

        if ( text.equals("/start") ) {
            sendMessage.setText("Welcome");
            sendMessage.setReplyMarkup(KeyboardButtonUtil.authMenu());
        } else if (userEntity != null) {
            System.out.println("userEntity != null");
            return userService.register(sendMessage, message);
        } else if (cardEntity != null) {
            return cardService.addCard(sendMessage, message);
        } else {
            return textHandler(text, sendMessage, message);
        }

        return sendMessage;
    }

    public SendMessage textHandler( String text, SendMessage sendMessage, Message message ){

        if ( text.equals("Kirish") ) {
            return userService.login(sendMessage, message);
        } else if (text.equals("Ro'yxatdan o'tish")) {
            return userService.register( sendMessage, message );
        } else if (text.equals("transfer")) {
            return transferService.transfer(sendMessage, message);
        } else if (text.equals("cards")) {
            return cardService.showCardsByUserId(sendMessage, message);
        } else if (text.equals("add card")) {
            return cardService.addCard(sendMessage, message);
        }
        return sendMessage;
    }


    public SendMessage getContact( Message message) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(message.getChatId());
        if ( HashMapUtil.registerHashMap.get(message.getChatId()) == null ) {
            return userService.login(sendMessage, message);
        }
        return userService.register(sendMessage,message);
    }


}
