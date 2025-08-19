/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.idiom.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import fon.idiom.serviceImpl.UISchemaService;
import java.io.IOException;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author User
 */
@CrossOrigin
@RestController
@RequestMapping("api/v1/schema")
public class UISchemaController {

    @Autowired
    private UISchemaService service;

    @GetMapping("/json-schema")
    public ResponseEntity<Map<String, Object>> getContractFormJsonSchema() {
        return ResponseEntity.ok(service.getContractFormJsonSchema());
    }

    @GetMapping("/ui-schema")
    public ResponseEntity<Map<String, Object>> getContractFormUISchema(
            @RequestParam(name = "type", required = false, defaultValue = "default") String type
    ) throws IOException {
        System.out.println("TYYYYPEEEE :::::::::::::::::: "+type);
        return ResponseEntity.ok(service.getContractFormUISchema(type));
    }

    @GetMapping("/addon-json-schema")
    public ResponseEntity<Map<String, Object>> getUIContractAddOnSchema() throws IOException {
        return ResponseEntity.ok(service.getUIContractAddOnSchema());
    }

    @GetMapping("/addon-ui-schema")
    public ResponseEntity<Map<String, Object>> getAddOnUISchema() throws IOException {
        return ResponseEntity.ok(service.getAddOnUISchema());
    }

    @GetMapping("/tariffpackage-json-schema")
    public ResponseEntity<Map<String, Object>> getTariffPackageSetSchema() throws IOException {
        return ResponseEntity.ok(service.getTariffPackageSetSchema());
    }

    @GetMapping("/tariffpackage-ui-schema")
    public ResponseEntity<Map<String, Object>> getTariffPackageUISchema() throws IOException {
        return ResponseEntity.ok(service.getTariffPackageUISchema());
    }
}
