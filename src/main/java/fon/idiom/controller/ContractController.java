/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.idiom.controller;

import fon.idiom.dto.ContractDto;
import fon.idiom.dto.CustomerContractDto;
import fon.idiom.dto.FullContractDto;
import fon.idiom.model.Contract;
import fon.idiom.serviceImpl.ContractServiceImpl;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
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
@RequestMapping("api/v1/contract")
public class ContractController {

    @Autowired
    private ContractServiceImpl service;

    @PostMapping
    public ResponseEntity<ContractDto> create(@RequestBody ContractDto dto) throws Exception {
        return ResponseEntity.ok(service.save(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractDto> getById(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContractDto> update(@PathVariable Long id, @RequestBody ContractDto dto) throws Exception {
        ContractDto updatedDto = new ContractDto(
                id, dto.customerId(), dto.tariffPackageId(), dto.startDate(), dto.endDate(), dto.status(), null
        );
        return ResponseEntity.ok(service.update(updatedDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws Exception {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<ContractDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}/full")
    public ResponseEntity<FullContractDto> getFullContract(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(service.getFullById(id));

    }

    @PostMapping("/full")
    public ResponseEntity<ContractDto> createContractAndCustomer(@RequestBody CustomerContractDto dto) throws Exception {
        ContractDto createdContract = service.saveFullContract(dto);
        return ResponseEntity.ok(createdContract);
    }
    

    
    @GetMapping("/{id}/with-addons")
    public ResponseEntity<ContractDto> getContractWithAddOns(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(service.getContractWithAddOns(id));
    }
}
