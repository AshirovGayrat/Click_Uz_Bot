package org.example.repo;

import org.example.entity.CardEntity;
import org.example.entity.UserEntity;

import java.io.*;

public class UserRepository {


    public boolean saveUser(UserEntity entity) {

        String filePath = "UserDataBase.txt";

        try {
            FileWriter fileWriter = new FileWriter(filePath, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(
                    entity.getId() + "#" +
                            entity.getPhoneNumber() + "#" +
                            entity.getFirstName() + "#" +
                            entity.getLastName());
            bufferedWriter.newLine();
            bufferedWriter.close();
            return true;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public UserEntity getUserByPhone(String phone) {

        try {
            FileReader reader = new FileReader("UserDataBase.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);

            String line = bufferedReader.readLine();

            while (line != null) {
                String[] data = line.split("#");
                if (data[1].equals(phone)) {
                    UserEntity userEntity = new UserEntity();
                    userEntity.setId(data[0]);
                    userEntity.setPhoneNumber(data[1]);
                    userEntity.setFirstName(data[2]);
                    userEntity.setLastName(data[3]);
                    return userEntity;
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

}

