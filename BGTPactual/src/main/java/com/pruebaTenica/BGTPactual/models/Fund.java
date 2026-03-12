package com.pruebaTenica.BGTPactual.models;


import lombok.Builder;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Builder
@Document(collation = "funds")
public class Fund {

    @Id
    private String id;
    @Indexed(unique = true)
    private String name;
    private Double minimunAmount;
    private String category;

    public Fund(String id, String name, Double minimunAmount, String category) {
        this.id = id;
        this.name = name;
        this.minimunAmount = minimunAmount;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getMinimunAmount() {
        return minimunAmount;
    }

    public void setMinimunAmount(Double minimunAmount) {
        this.minimunAmount = minimunAmount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
