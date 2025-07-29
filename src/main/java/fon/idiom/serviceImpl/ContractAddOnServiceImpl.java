/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.idiom.serviceImpl;

import fon.idiom.dto.ContractAddOnDto;
import fon.idiom.mapper.ContractAddOnMapper;
import fon.idiom.model.ContractAddOn;
import fon.idiom.repository.ContractAddOnRepository;
import fon.idiom.service.TelcoService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author User
 */
@Service
public class ContractAddOnServiceImpl implements TelcoService<ContractAddOnDto, Long> {

    @Autowired
    ContractAddOnRepository repository;
    @Autowired
    ContractAddOnMapper mapper;

    @Override
    public ContractAddOnDto save(ContractAddOnDto dto) {
        ContractAddOn entity = mapper.toEntity(dto);
        return mapper.toDto(repository.save(entity));
    }

    @Override
    public ContractAddOnDto getById(Long id) throws Exception {
        return repository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new Exception("ContractAddOn not found"));
    }

    @Override
    public ContractAddOnDto update(ContractAddOnDto dto) throws Exception {
        ContractAddOn existing = repository.findById(dto.id())
                .orElseThrow(() -> new Exception("ContractAddOn not found"));

        existing.setActivationDate(dto.activationDate());
        return mapper.toDto(repository.save(existing));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        if (!repository.existsById(id)) {
            throw new Exception("ContractAddOn not found");
        }
        repository.deleteById(id);
    }

    @Override
    public List<ContractAddOnDto> getAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}
