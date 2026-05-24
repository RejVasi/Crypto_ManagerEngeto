package com.rejvasi.Crypto_Manager.Controller.DTO;

public class CryptoRequest
{
    private String name;
    private String symbol;
    private Double price;
    private Double quantity;

    //region Getters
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
    //endregion
}
