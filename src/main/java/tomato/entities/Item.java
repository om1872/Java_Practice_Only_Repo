package tomato.entities;

import java.util.UUID;

public class Item {
    String id;
    String code;
    String name;
    Double price;

    public Item(String code, String name, Double price) {
        this.id = UUID.randomUUID().toString();
        this.code = code;
        this.name = name;
        this.price = price;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Item getCopy() {
        return new Item(code, name, price);
    }
}
