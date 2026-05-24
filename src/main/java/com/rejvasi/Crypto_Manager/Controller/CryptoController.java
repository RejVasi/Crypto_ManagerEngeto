package com.rejvasi.Crypto_Manager.Controller;

import com.rejvasi.Crypto_Manager.Controller.DTO.CryptoRequest;
import com.rejvasi.Crypto_Manager.Model.Crypto;
import com.rejvasi.Crypto_Manager.Model.SortType;
import com.rejvasi.Crypto_Manager.Service.CryptoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("api/v1")
public class CryptoController
{
    @Autowired
    CryptoService cryptoService;

    @GetMapping("/cryptos")
    public List<Crypto> getAllCrypto(@RequestParam(required = false, defaultValue = "none") String sort)
    {
        SortType sortType;
        switch (sort.toLowerCase())
        {
  
            case "price":
                sortType = SortType.PRICE;
                break;
            case "name":
                sortType = SortType.NAME;
                break;
            case "quantity":
                sortType = SortType.QUANTITY;
                break;
            default:
                sortType = SortType.NONE;
        }
        return cryptoService.getAllCrypto(sortType);
    }

    @GetMapping("/cryptos/{id}")
    public Optional<Crypto> getOneCrypto(@PathVariable("id") UUID cryptoUUID)
    {
        return cryptoService.getOneCrypto(cryptoUUID);
    }

    @PostMapping("/cryptos")
    public Crypto addNewCrypto(@RequestBody CryptoRequest cryptoRequest)
    {
        return cryptoService.addNewCrypto(cryptoRequest);

    }

    @PutMapping("/cryptos/{id}")
    public Optional<Crypto> modifyCrypto(@PathVariable("id") UUID cryptoUUID, @RequestBody CryptoRequest cryptoRequest)
    {
        return cryptoService.modifyCrypto(cryptoUUID,cryptoRequest);
    }

    @GetMapping("/cryptos/portfolio-value")
    public Optional<Double> getPortfolioValue()
    {
        return cryptoService.getPortfolioValue();
    }
}
