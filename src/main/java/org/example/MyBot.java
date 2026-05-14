package org.example;


import org.example.controller.MainController;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.User;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class MyBot extends TelegramLongPollingBot {

    private final MainController mainController = new MainController();


    @Override
    public void onUpdateReceived(Update update) {

        if (update.hasMessage()) {

            Message message = update.getMessage();
            System.out.print(message.getChatId());
            System.out.println("   " + message.getFrom().getUserName());

            if (message.hasText()) {
                send(mainController.messageHandler(message));
            } else if (message.hasContact()) {
                send(mainController.getContact(message));
            }
        } else if (update.hasCallbackQuery()) {
            Message message = (Message) update.getCallbackQuery().getMessage();
            User user = update.getCallbackQuery().getFrom();
            String text = update.getCallbackQuery().getData(); // kirim_calback
        }

    }

    @Override
    public String getBotUsername() {
        return "@D1Generation_bot";
    }

    @Override
    public String getBotToken() {
        return "7626483124:AAHY5h37nwNC_6LEMfshQ0WMKTkvEs9VcYY";
    }

    public void send(SendMessage sendMessage) {
        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }


}
