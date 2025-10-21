package net.titan.designpatterns.adapter;

public class CryptoAdapter implements Cryptographe{


    OldCryptoLib cryptoLib;

    public CryptoAdapter() {
        cryptoLib = new OldCryptoLib();
    }


    @Override
    public String crypter(String data) {
        return cryptoLib.cypher(data);
    }

    @Override
    public String decrypter(String data) {
        return cryptoLib.decypher(data);
    }
}
