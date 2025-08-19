/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.idiom.serviceImpl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import fon.idiom.model.AddOn;
import fon.idiom.model.Contract;
import fon.idiom.model.ContractStatus;
import fon.idiom.model.TariffPackage;
import fon.idiom.repository.AddOnRepository;
import fon.idiom.repository.ContractRepository;
import fon.idiom.repository.TariffPackageRepository;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author User
 */
@Service
public class UISchemaService {

    @Autowired
    private TariffPackageRepository tpRepository;

    @Autowired
    private AddOnRepository addOnRepository;

    @Autowired
    private ContractRepository contractRepository;

    public Map<String, Object> getContractFormJsonSchema() {
        try (InputStream inputStream = getClass().getResourceAsStream("/schema/contract-form-schema.json")) {

            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> schema = mapper.readValue(inputStream, new TypeReference<>() {
            });

            List<TariffPackage> packages = tpRepository.findAll();
            List oneOfPackages = packages.stream()
                    .map(tp -> Map.of(
                    "const", tp.getId(),
                    "title", String.format("%s (%dGB, %dmin, %d SMS, %.2f RSD)",
                            tp.getName(), tp.getDataInGB(), tp.getCallMinutes(), tp.getSmsCount(), tp.getMonthlyFee())
            ))
                    .toList();

            Map<String, Object> tariffField = Map.of(
                    "type", "integer",
                    "title", "Tariff Package",
                    "oneOf", oneOfPackages
            );

            List<AddOn> addOns = addOnRepository.findAll();
            List oneOfAddOns = addOns.stream()
                    .map(addOn -> Map.of(
                    "const", addOn.getId(),
                    "title", String.format("%s (%.2f RSD) - %s",
                            addOn.getName(),
                            addOn.getAdditionalFee(),
                            addOn.getDescription())
            ))
                    .toList();

            Map<String, Object> addOnField = Map.of(
                    "type", "array",
                    "title", "Add-Ons",
                    "uniqueItems", true,
                    "items", Map.of(
                            "type", "integer",
                            "oneOf", oneOfAddOns
                    )
            );

            Map<String, Object> properties = (Map<String, Object>) schema.get("properties");
            Map<String, Object> contract = (Map<String, Object>) properties.get("contract");
            Map<String, Object> contractProps = (Map<String, Object>) contract.get("properties");

            contractProps.put("tariffPackageId", tariffField);
            contractProps.put("addOns", addOnField);

            return schema;

        } catch (IOException e) {
            throw new RuntimeException("Failed to load form schema", e);
        }
    }

    public Map<String, Object> getContractFormUISchema(String type) {
        String resource;
        if (type.equals("tabs")) {
            resource = "/schema/contract-form-tabs-ui-schema.json";

        } else {
            resource = "/schema/contract-ui-schema.json";

        }
        try (InputStream inputStream = getClass().getResourceAsStream(resource)) {

            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> schema = mapper.readValue(inputStream, new TypeReference<>() {
            });

            return schema;

        } catch (IOException e) {
            throw new RuntimeException("Failed to load ui schema", e);
        }
    }

    public Map<String, Object> getUIContractAddOnSchema() {
        try (InputStream inputStream = getClass().getResourceAsStream("/schema/contract-addon-form-schema.json")) {

            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> schema = mapper.readValue(inputStream, new TypeReference<>() {
            });

            List<AddOn> addOns = addOnRepository.findAll();
            List addOnOptions = addOns.stream().map(addOn -> Map.of(
                    "const", addOn.getId(),
                    "title", addOn.getName() + " - " + addOn.getAdditionalFee() + " RSD"
            )).toList();

            List<Contract> contracts = contractRepository.findAll();
            List contractOptions = contracts.stream().map(contract -> Map.of(
                    "const", contract.getId(),
                    "title", "Contract #" + contract.getId()
            //                            + " - " + contract.getStatus()
            )).toList();

            Map<String, Object> props = (Map<String, Object>) schema.get("properties");
            props.put("addOnId", Map.of(
                    "type", "integer",
                    "title", "Add-On",
                    "oneOf", addOnOptions
            ));
            props.put("contractId", Map.of(
                    "type", "integer",
                    "title", "Contract",
                    "oneOf", contractOptions
            ));

            return schema;

        } catch (IOException e) {
            throw new RuntimeException("Failed to load contract add-on form schema", e);
        }
    }

    public Map<String, Object> getAddOnUISchema() {
        try (InputStream inputStream = getClass().getResourceAsStream("/schema/contract-addon-ui-schema.json")) {

            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> schema = mapper.readValue(inputStream, new TypeReference<>() {
            });

            return schema;

        } catch (IOException e) {
            throw new RuntimeException("Failed to load ui schema", e);
        }
    }

    public Map<String, Object> getTariffPackageSetSchema() {
        try (InputStream inputStream = getClass().getResourceAsStream("/schema/tariffpackage-set-schema.json")) {
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> schema = mapper.readValue(inputStream, new TypeReference<>() {
            });

            List<TariffPackage> packages = tpRepository.findAll();

            List<Map<String, Object>> items = packages.stream()
                    .map(tp -> {
                        Map<String, Object> item = new HashMap<>();
                        item.put("name", tp.getName() != null ? tp.getName() : "");
                        item.put("monthlyFee", tp.getMonthlyFee() != null ? tp.getMonthlyFee() : 0.0);
                        item.put("dataInGB", tp.getDataInGB());
                        item.put("callMinutes", tp.getCallMinutes());
                        item.put("smsCount", tp.getSmsCount());
                        return item;
                    })
                    .toList();

//            
//            List oneOfList = packages.stream()
//                .map(tp -> Map.of(
//                    "const", tp.getId(),
//                    "title", String.format("%s - %dGB, %dmin, %d SMS (%.2f RSD)",
//                        tp.getName(), tp.getDataInGB(), tp.getCallMinutes(),
//                        tp.getSmsCount(), tp.getMonthlyFee())
//                ))
//                .toList();
            Map<String, Object> properties = (Map<String, Object>) schema.get("properties");
            Map<String, Object> tariffPackages = new HashMap<>();
            tariffPackages.put("type", "array");
            tariffPackages.put("title", "Tariff Packages");

            Map<String, Object> itemDef = (Map<String, Object>) ((Map<String, Object>) properties.get("tariffPackages")).get("items");
            if (itemDef != null) {
                tariffPackages.put("items", itemDef);
            }

            tariffPackages.put("default", items);
            properties.put("tariffPackages", tariffPackages);

            return schema;

        } catch (IOException e) {
            throw new RuntimeException("Failed to load tariff package list schema", e);
        }
    }

    public Map<String, Object> getTariffPackageUISchema() {
        try (InputStream inputStream = getClass().getResourceAsStream("/schema/tariffpackage-set-ui-schema.json")) {

            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> schema = mapper.readValue(inputStream, new TypeReference<>() {
            });

            return schema;

        } catch (IOException e) {
            throw new RuntimeException("Failed to load ui schema", e);
        }
    }
}
