package net.titan.designpatterns.builder;

public class Director {



    public RequestSql complexSqlRequest(Builder builder){
        return builder.select("*")
                .from("User")
                .where("user.name = reda")
                .build();
    }

    public RequestSql orderByRequest(Builder builder){
        return builder.select("*")
                .from("User")
                .where("user.name")
                .orderBy("ASC")
                .limit("5")
                .build();
    }
}
