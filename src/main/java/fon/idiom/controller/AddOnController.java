/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.idiom.controller;

import fon.idiom.dto.AddOnDto;
import fon.idiom.dto.TariffPackageDto;
import fon.idiom.serviceImpl.AddOnServiceImpl;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
@RestController
@RequestMapping("/api/v1/addons")
public class AddOnController {

    @Autowired
    AddOnServiceImpl service;

    @PostMapping
    public ResponseEntity<AddOnDto> save(@RequestBody AddOnDto dto) {
        return ResponseEntity.ok(service.save(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AddOnDto> getById(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping
    public ResponseEntity<AddOnDto> update(@RequestBody AddOnDto dto) throws Exception {
        return ResponseEntity.ok(service.update(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws Exception {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<AddOnDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
    
    @PostMapping("/bulk")
    public ResponseEntity<List<AddOnDto>> saveBulk(@RequestBody List<AddOnDto> dtos) {
        List<AddOnDto> saved = service.saveAll(dtos);
        return ResponseEntity.ok(saved);
    }
}
