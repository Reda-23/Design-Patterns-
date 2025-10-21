package net.titan.designpatterns.builder;

public class RequestBuilder implements Builder {

    RequestSql requestSql;

    public RequestBuilder() {
        requestSql = new RequestSql();
    }


    @Override
    public Builder select(String select) {
        requestSql.setSelect(select);
        return this;
    }

    @Override
    public Builder from(String from) {
        requestSql.setFrom(from);
        return this;
    }

    @Override
    public Builder where(String where) {
        requestSql.setWhere(where);
        return this;
    }

    @Override
    public Builder orderBy(String orderBy) {
        requestSql.setOrderBy(orderBy);
        return this;
    }

    @Override
    public Builder limit(String limit) {
        requestSql.setLimit(limit);
        return this;
    }

    @Override
    public RequestSql build() {
        return this.requestSql;
    }


}
