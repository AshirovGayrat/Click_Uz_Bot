package org.example.repo;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class TransferRepository {
    public String getCardNumberById(Long id){

        try {
            FileReader reader = new FileReader("UserDataBase.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);

            String line = bufferedReader.readLine();

            while (line != null){
                String[] user = line.split("#");
                if (user[0].equals(String.valueOf(id))){
                    return user[4];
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
