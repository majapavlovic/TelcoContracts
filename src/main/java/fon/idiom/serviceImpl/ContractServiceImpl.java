/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.idiom.serviceImpl;

import fon.idiom.dto.ContractAddOnDto;
import fon.idiom.dto.ContractDto;
import fon.idiom.dto.CustomerContractDto;
import fon.idiom.dto.CustomerDto;
import fon.idiom.dto.FullContractDto;
import fon.idiom.mapper.ContractAddOnMapper;
import fon.idiom.mapper.ContractMapper;
import fon.idiom.model.AddOn;
import fon.idiom.model.Contract;
import fon.idiom.model.ContractAddOn;
import fon.idiom.repository.AddOnRepository;
import fon.idiom.repository.ContractAddOnRepository;
import fon.idiom.repository.ContractRepository;
import fon.idiom.repository.CustomerRepository;
import fon.idiom.repository.TariffPackageRepository;
import java.util.List;
import fon.idiom.service.TelcoService;
import jakarta.transaction.Transactional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author User
 */
@Service
public class ContractServiceImpl implements TelcoService<ContractDto, Long> {

    @Autowired
    private ContractRepository contractRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ContractAddOnRepository contractAddOnRepository;

    @Autowired
    private TariffPackageRepository tariffPackageRepository;

    @Autowired
    private AddOnRepository addOnRepository;

    @Autowired
    private CustomerServiceImpl custService;

    @Autowired
    private ContractMapper mapper;

    @Autowired
    private ContractAddOnMapper contractAddOnMapper;

    @Override
    public ContractDto save(ContractDto dto) throws Exception {
        Contract contract = mapper.toEntity(dto);

        contract.setCustomer(customerRepository.findById(dto.customerId())
                .orElseThrow(() -> new Exception("Customer not found")));
        contract.setTariffPackage(tariffPackageRepository.findById(dto.tariffPackageId())
                .orElseThrow(() -> new Exception("Tariff package not found")));

        Contract savedContract = contractRepository.save(contract);
        if (dto.addOns() != null && !dto.addOns().isEmpty()) {
            List<ContractAddOn> links = dto.addOns().stream()
                    .map(addOnId -> {
                        AddOn addon = addOnRepository.findById(addOnId)
                                .orElseThrow(() -> new RuntimeException("AddOn not found: " + addOnId));
                        return new ContractAddOn(savedContract, addon);
                    })
                    .collect(Collectors.toList());

            contractAddOnRepository.saveAll(links);
        }

        return mapper.toDto(savedContract);

    }

    @Override
    public ContractDto getById(Long id) throws Exception {
        return contractRepository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new Exception("Contract not found"));
    }

    @Override
    public ContractDto update(ContractDto dto) throws Exception {
        Contract contract = contractRepository.findById(dto.id())
                .orElseThrow(() -> new Exception("Contract not found"));

        mapper.updateEntityFromDto(dto, contract);

        contract.setCustomer(customerRepository.findById(dto.customerId())
                .orElseThrow(() -> new Exception("Customer not found")));
        contract.setTariffPackage(tariffPackageRepository.findById(dto.tariffPackageId())
                .orElseThrow(() -> new Exception("Tariff package not found")));

        contract = contractRepository.save(contract);
        return mapper.toDto(contract);
    }

    @Override
    public void deleteById(Long id) throws Exception {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(() -> new Exception("Contract not found"));
        contractRepository.delete(contract);
    }

    @Override
    public List<ContractDto> getAll() {
        return contractRepository.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public FullContractDto getFullById(Long id) throws Exception {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(() -> new Exception("Contract not found"));
        return mapper.contractToFullDto(contract);
    }

    @Transactional
    public ContractDto saveFullContract(CustomerContractDto dto) throws Exception {
        CustomerDto cust = custService.save(dto.customer());

        ContractDto conDto = dto.contract();
        ContractDto contract = new ContractDto(
                null,
                cust.customerId(),
                conDto.tariffPackageId(),
                conDto.startDate(),
                conDto.endDate(),
                conDto.status(),
                conDto.addOns()
        );

        return save(contract);
    }

//    public ContractDto getContractWithAddOns(Long contractId) throws Exception {
//        Contract contract = contractRepository.findById(contractId)
//                .orElseThrow(() -> new Exception("Contract not found"));
//
//        ContractDto dto = mapper.toDto(contract);
//
//        List<ContractAddOn> addOns = contractAddOnRepository.findByContractId(contractId);
//        List<ContractAddOnDto> addOnDtos = addOns.stream()
//                .map(contractAddOnMapper::toDto)
//                .toList();
//
//        return new ContractDto(
//                dto.id(),
//                dto.customerId(),
//                dto.tariffPackageId(),
//                dto.startDate(),
//                dto.endDate(),
//                dto.status(),
//                addOnDtos
//        );
//    }

}
