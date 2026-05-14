package org.example.repo;

import org.example.entity.CardEntity;
import org.example.entity.UserCardEntity;

import java.io.*;

public class CardRepository {

    public void saveUserCard(UserCardEntity entity) {
        String filePath = "UserCard.txt";

        try {
            FileWriter fileWriter = new FileWriter(filePath, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(entity.getUserId() + "#" + entity.getCardId());
            bufferedWriter.newLine();
            bufferedWriter.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public CardEntity getCardEntityByCardNumber(String cardNumber) {

        try {
            FileReader reader = new FileReader("CardDataBase.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);

            String line = bufferedReader.readLine();

            while (line != null) {
                String[] data = line.split("#");
                if (data[1].equals(cardNumber)) {
                    CardEntity card = new CardEntity();
                    card.setId(data[0]);
                    card.setCardNumber(data[1]);
                    card.setBalance(Double.parseDouble(data[2]));
                    card.setExpiryDate(data[3]);
                    card.setCardName(data[4]);
                    card.setSmsNotificationPhoneNumber(data[5]);
                    return card;
                }
                line = bufferedReader.readLine();
            }
            bufferedReader.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public CardEntity getCardWithPhoneNumber(String phone) {

        try {
            FileReader reader = new FileReader("CardDataBase.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);

            String line = bufferedReader.readLine();

            while (line != null) {
                String[] data = line.split("#");
                if (data[5].equals(phone)) {
                    CardEntity card = new CardEntity();
                    card.setId(data[0]);
                    card.setCardNumber(data[1]);
                    card.setBalance(Double.parseDouble(data[2]));
                    card.setExpiryDate(data[3]);
                    card.setCardName(data[4]);
                    card.setSmsNotificationPhoneNumber(data[5]);
                    return card;
                }
                line = bufferedReader.readLine();
            }
            bufferedReader.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public CardEntity getCardById(String id) {

        try {
            FileReader reader = new FileReader("CardDataBase.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);

            String line = bufferedReader.readLine();

            while (line != null) {
                String[] data = line.split("#");
                if (data[0].equals(id)) {
                    CardEntity card = new CardEntity();
                    card.setId(data[0]);
                    card.setCardNumber(data[1]);
                    card.setBalance(Double.parseDouble(data[2]));
                    card.setExpiryDate(data[3]);
                    card.setCardName(data[4]);
                    card.setSmsNotificationPhoneNumber(data[5]);
                    return card;
                }
                line = bufferedReader.readLine();
            }
            bufferedReader.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public String getCardsByUserId(String userId) {
        StringBuilder builder = new StringBuilder();

        try {
            FileReader reader = new FileReader("UserCard.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);

            String line = bufferedReader.readLine();

            while (line != null) {
                String[] data = line.split("#");

                CardEntity card = getCardById(data[1]);

                if (card != null) {
                    builder.append("==============\n");
                    builder.append("\nKarta nomi: ").append(card.getCardName());
                    builder.append("\nKarta raqami: ").append(card.getCardNumber());
                    builder.append("\nKarta balansi: ").append(card.getBalance());
                    builder.append("\n");
                }

                line = bufferedReader.readLine();
            }
            bufferedReader.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return builder.toString();
    }
}
