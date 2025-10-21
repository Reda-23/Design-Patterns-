package net.titan.designpatterns.builder;

public interface Builder {


    Builder select(String select);
    Builder from(String from);
    Builder where(String where);
    Builder orderBy(String orderBy);
    Builder limit(String limit);
    RequestSql build();

}
