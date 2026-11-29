package com.orenk.service;

import com.orenk.model.Ogrenci;
import com.orenk.repository.OgrenciRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OgrenciService {

    private final OgrenciRepository repository;

    public OgrenciService(OgrenciRepository repository) {
        this.repository = repository;
    }

    public Ogrenci kaydet(Ogrenci ogrenci) {
        return repository.save(ogrenci);
    }

    public List<Ogrenci> tumOgrencileriGetir() {
        return repository.findAll();
    }

    public void sil(Long id) {
        repository.deleteById(id);
    }
}