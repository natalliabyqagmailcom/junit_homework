package guru.qa.data;

public enum Product {

    TABLE("table"),
    LAMP("lamp"),
    PLATE("plate");

    public final String query;

    Product(String query) {
      this.query = query;
    }

    public String getQuery() {
        return query;
    }


}
