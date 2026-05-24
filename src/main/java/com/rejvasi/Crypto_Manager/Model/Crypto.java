package com.rejvasi.Crypto_Manager.Model;

import java.util.UUID;


public class Crypto
{
    private UUID id;
    private String name;
    private String symbol;
    private Double price;
    private Double quantity;

    public Crypto(UUID uuid, String name, String symbol, Double price, Double quantity)
    {
        this.id = uuid;
        this.name = name;
        this.symbol = symbol;
        this.price = price;
        this.quantity = quantity;
    }

    //region Getters and Setters

    public Double getQuantity() {
        return quantity;
    }

    public Double getPrice() {
        return price;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public UUID getId() {
        return id;
    }



    public void setName(String name) {
        this.name = name;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    //endregion
}
