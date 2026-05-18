package com.hesias.utils;

import java.util.HashMap;
import java.util.Map;

public class Injector {

    public static Map<String,Object> types = new HashMap<>();

    public static void register(String instanceName, Object instance){
        if(!types.containsKey(instanceName)){
            types.put(instanceName, instance);
        }
    }

    public static Object getInstance(String instanceName){
        return types.get(instanceName);
    }
}
