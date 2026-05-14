package org.example.service;

import org.example.entity.UserEntity;
import org.example.enums.RegisterStep;
import org.example.repo.UserRepository;
import org.example.util.HashMapUtil;
import org.example.util.KeyboardButtonUtil;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;

public class UserService {

    private final UserRepository userRepository = new UserRepository();

    public SendMessage register(SendMessage sendMessage, Message message) {
        Long id = message.getChatId();

        UserEntity entity = HashMapUtil.registerHashMap.get( id );

        if (entity == null)  {
            sendMessage.setText("Telefon raqamni yuborish uchun pasdagi tugmani bosing");
            sendMessage.setReplyMarkup(KeyboardButtonUtil.shareContact());
            UserEntity user = new UserEntity();
            user.setStep(RegisterStep.PHONE_NUMBER);
            user.setId(String.valueOf(id));
            HashMapUtil.registerHashMap.put(id, user);
        } else if ( entity.getStep().equals(RegisterStep.PHONE_NUMBER) ) {
            entity.setPhoneNumber( message.getContact().getPhoneNumber() );
            entity.setStep(RegisterStep.FIRST_NAME);
            sendMessage.setText("Ismingizni kiriting");
            HashMapUtil.registerHashMap.put(id, entity);
        } else if (entity.getStep().equals(RegisterStep.FIRST_NAME)) {
            entity.setFirstName(message.getText());
            entity.setStep(RegisterStep.LAST_NAME);
            sendMessage.setText("Familiyangizni kiriting");
            HashMapUtil.registerHashMap.put(id, entity);
        } else if (entity.getStep().equals(RegisterStep.LAST_NAME)) {
            entity.setLastName(message.getText());
            boolean res = userRepository.saveUser(entity);
            sendMessage.setText("Success");
            HashMapUtil.registerHashMap.remove(id);
            sendMessage.setReplyMarkup( KeyboardButtonUtil.mainMenu() );
        } else if (entity.getStep().equals(RegisterStep.CARD)) {
        }

        return sendMessage;
    }

    public SendMessage login(SendMessage sendMessage, Message message) {

        if ( message.hasContact() ) {
            if ( userRepository.getUserByPhone(message.getContact().getPhoneNumber()) != null ) {
                sendMessage.setText("Welcome back");
                sendMessage.setReplyMarkup( KeyboardButtonUtil.mainMenu() );
            }
        }
        else {
            sendMessage.setText("Telefon raqamni yuborish uchun pasdagi tugmani bosing");
            sendMessage.setReplyMarkup(KeyboardButtonUtil.shareContact());
        }

        return sendMessage;
    }
}
