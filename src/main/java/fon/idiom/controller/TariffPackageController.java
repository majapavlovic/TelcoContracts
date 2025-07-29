/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.idiom.controller;

import fon.idiom.dto.TariffPackageDto;
import fon.idiom.serviceImpl.TariffPackageServiceImpl;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author User
 */
@CrossOrigin
@RestController
@RequestMapping("api/v1/tariff-package")
public class TariffPackageController {

    @Autowired
    private TariffPackageServiceImpl service;

    @PostMapping
    public ResponseEntity<TariffPackageDto> create(@RequestBody TariffPackageDto dto) throws Exception {
        return ResponseEntity.ok(service.save(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TariffPackageDto> getById(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TariffPackageDto> update(@PathVariable Long id, @RequestBody TariffPackageDto dto) throws Exception {
        TariffPackageDto updatedDto = new TariffPackageDto(
                id, dto.name(), dto.monthlyFee(), dto.dataInGB(), dto.callMinutes(), dto.smsCount()
        );
        return ResponseEntity.ok(service.update(updatedDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws Exception {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<TariffPackageDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<TariffPackageDto>> saveBulk(@RequestBody List<TariffPackageDto> dtos) {
        List<TariffPackageDto> saved = service.saveAll(dtos);
        return ResponseEntity.ok(saved);
    }
}
