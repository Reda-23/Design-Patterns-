package net.titan.designpatterns.adapter;

import java.util.Base64;

public  class OldCryptoLib {

    String cypher(String data){
        return Base64.getEncoder().encodeToString(data.getBytes());
    }

    String decypher (String data){
        byte[] decode = Base64.getDecoder().decode(data.getBytes());
        return new String(decode);
    }
}
