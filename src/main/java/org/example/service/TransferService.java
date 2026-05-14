package org.example.service;

import org.example.entity.TransferEntity;
import org.example.enums.TransferStep;
import org.example.repo.TransferRepository;
import org.example.temp.Temp;
import org.example.util.HashMapUtil;
import org.example.util.InlineButtonUtil;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;

import java.util.HashMap;

public class TransferService {

    private  final TransferRepository repository = new TransferRepository();

    public SendMessage transfer(SendMessage sendMessage, Message message) {
        Long id = message.getChatId();
        TransferEntity transfer = HashMapUtil.transferHashMap.get(id);
        if ( transfer == null ) {
            TransferEntity entity = new TransferEntity();
            entity.setSenderUserId(id);
            entity.setStep(TransferStep.CARD);
            HashMapUtil.transferHashMap.put(id , entity);
            sendMessage.setText("Karta raqam kiriting");
        } else if (transfer.getStep().equals(TransferStep.CARD)) {
            transfer.setGetterCardNumber(message.getText());
            transfer.setSenderCardNumber(repository.getCardNumberById(id));
            transfer.setStep(TransferStep.SUMMA);
            sendMessage.setText("Summani kiriting");
            HashMapUtil.transferHashMap.put(id,transfer);
        } else if (transfer.getStep().equals(TransferStep.SUMMA)) {
            transfer.setAmount(Double.parseDouble(message.getText()));
            sendMessage.setText("Success");
            sendMessage.setReplyMarkup(InlineButtonUtil.chekButton(transfer.getId()));
            HashMapUtil.transferHashMap.remove(id);
        }

        return sendMessage;
    }
}
