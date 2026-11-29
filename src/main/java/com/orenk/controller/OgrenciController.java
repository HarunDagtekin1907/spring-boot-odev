package com.orenk.controller;
import com.orenk.model.Ogrenci;
import com.orenk.service.OgrenciService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ogrenciler")
public class OgrenciController {

    private final OgrenciService service;

    public OgrenciController(OgrenciService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ogrenci> listele() {
        return service.tumOgrencileriGetir();
    }

    @PostMapping
    public Ogrenci ekle(@RequestBody Ogrenci ogrenci) {
        return service.kaydet(ogrenci);
    }

    @DeleteMapping("/{id}")
    public void sil(@PathVariable Long id) {
        service.sil(id);
    }
}