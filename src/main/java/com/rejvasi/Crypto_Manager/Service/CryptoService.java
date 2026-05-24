package com.rejvasi.Crypto_Manager.Service;

import com.rejvasi.Crypto_Manager.Controller.CryptoController;
import com.rejvasi.Crypto_Manager.Controller.DTO.CryptoRequest;
import com.rejvasi.Crypto_Manager.Model.Crypto;
import com.rejvasi.Crypto_Manager.Model.SortType;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.stream.Stream;

@Service
public class CryptoService
{
    List<Crypto> cryptoList = new ArrayList<>();

    public Optional<Crypto> getOneCrypto(UUID cryptoUUID)
    {
        return this.cryptoList.stream()
                .filter(crypto -> crypto.getId().equals(cryptoUUID))
                .findFirst();
    }

    public List<Crypto> getAllCrypto(SortType sortType)
    {
        return switch(sortType)
        {
            case PRICE -> cryptoList.stream()
                    .sorted(Comparator.comparing(Crypto::getPrice))
                    .toList();
            case NAME -> cryptoList.stream()
                    .sorted(Comparator.comparing(Crypto::getName))
                    .toList();
            case QUANTITY -> cryptoList.stream()
                    .sorted(Comparator.comparing(Crypto::getQuantity))
                    .toList();
            default -> cryptoList;
        };
    }

    public Crypto addNewCrypto(CryptoRequest cryptoRequest)
    {
        Crypto crypto = new Crypto(
                UUID.randomUUID(),
                cryptoRequest.getName(),
                cryptoRequest.getSymbol(),
                cryptoRequest.getPrice(),
                cryptoRequest.getQuantity()
        );

        this.cryptoList.add(crypto);

        return crypto;
    }

    public Optional<Crypto> modifyCrypto(UUID cryptoUUID, CryptoRequest cryptoRequest)
    {
        Optional<Crypto> crypto = this.cryptoList.stream()
                .filter(c -> c.getId().equals(cryptoUUID))
                .findFirst();

        if(crypto.isPresent())
        {
            Crypto foundCrypto = crypto.get();

            foundCrypto.setName(cryptoRequest.getName());
            foundCrypto.setSymbol(cryptoRequest.getSymbol());
            foundCrypto.setPrice(cryptoRequest.getPrice());
            foundCrypto.setQuantity(cryptoRequest.getQuantity());

            return Optional.of(foundCrypto);

        }
        return Optional.empty();
    }

    public Optional<Double> getPortfolioValue()
    {
        return Optional.of(this.cryptoList.stream()
                .mapToDouble(crypto -> crypto.getPrice() * crypto.getQuantity())
                .sum()
        );
    }
}
