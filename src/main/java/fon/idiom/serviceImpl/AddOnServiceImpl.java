/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.idiom.serviceImpl;

import fon.idiom.dto.AddOnDto;
import fon.idiom.mapper.AddOnMapper;
import fon.idiom.model.AddOn;
import fon.idiom.repository.AddOnRepository;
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
public class AddOnServiceImpl implements TelcoService<AddOnDto, Long> {

    @Autowired
    private AddOnRepository addOnRepository;

    @Autowired
    private AddOnMapper mapper;

    @Override
    public AddOnDto save(AddOnDto dto) {
        AddOn entity = mapper.toEntity(dto);
        return mapper.toDto(addOnRepository.save(entity));
    }

    @Override
    public AddOnDto getById(Long id) throws Exception {
        return addOnRepository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new Exception("Add-on not found"));
    }

    @Override
    public AddOnDto update(AddOnDto dto) throws Exception {
        AddOn existing = addOnRepository.findById(dto.id())
                .orElseThrow(() -> new Exception("Add-on not found"));

        existing.setName(dto.name());
        existing.setDescription(dto.description());
        existing.setAdditionalFee(dto.additionalFee());

        return mapper.toDto(addOnRepository.save(existing));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        if (!addOnRepository.existsById(id)) {
            throw new Exception("Add-on not found");
        }
        addOnRepository.deleteById(id);
    }

    @Override
    public List<AddOnDto> getAll() {
        return addOnRepository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
    
     public List<AddOnDto> saveAll(List<AddOnDto> dtos) {
        List<AddOn> entities = mapper.toEntityList(dtos);
        List<AddOn> saved = addOnRepository.saveAll(entities);
        return mapper.toDtoList(saved);
    }
}
