package com.example.crypto.web;

import com.example.crypto.core.CryptoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class CryptoController {

    private final CryptoService service = new CryptoService();

    @PostMapping("/crypt")
    public String crypt(@RequestBody String text) throws Exception {
        return service.encrypt(text);
    }

    @GetMapping("/decrypt")
    public String decrypt(@RequestParam String text) throws Exception {
        return service.decrypt(text);
    }

    @PostMapping("/hash")
    public String hash(@RequestBody String text) throws Exception {
        return service.sha256(text);
    }
}