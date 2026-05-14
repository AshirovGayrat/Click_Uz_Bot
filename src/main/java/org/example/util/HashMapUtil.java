package org.example.util;

import org.example.entity.CardEntity;
import org.example.entity.TransferEntity;
import org.example.entity.UserEntity;

import java.util.HashMap;
import java.util.Map;

public class HashMapUtil {

    public static HashMap<Long, UserEntity> registerHashMap = new HashMap<>();

    public static HashMap< Long, TransferEntity> transferHashMap = new HashMap<>();

    public static Map<Long, CardEntity> cardHashMap = new HashMap<>();


}
