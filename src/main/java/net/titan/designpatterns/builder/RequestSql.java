package net.titan.designpatterns.builder;

public class RequestSql {

    private String select;
    private String from;
    private String where;
    private String orderBy;
    private String limit;

    public void setSelect(String select) {
        this.select = select;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public void setWhere(String where) {
        this.where = where;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

    public void setLimit(String limit) {
        this.limit = limit;
    }

    public String afficher(){
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ").append(select).append(" FROM ").append(from);
        if (where != null ) sb.append(" WHERE ").append(where);
        if (orderBy != null) sb.append(" ORDER BY ").append(orderBy);
        if (limit != null) sb.append(" LIMIT ").append(limit);
        sb.append(" ;");
        return sb.toString();
    }
}
