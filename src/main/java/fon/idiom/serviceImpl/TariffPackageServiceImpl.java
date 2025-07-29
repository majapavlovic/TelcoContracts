/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.idiom.serviceImpl;

import fon.idiom.dto.TariffPackageDto;
import fon.idiom.mapper.TariffPackageMapper;
import fon.idiom.model.TariffPackage;
import fon.idiom.repository.TariffPackageRepository;
import fon.idiom.service.TelcoService;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author User
 */
@Service
public class TariffPackageServiceImpl implements TelcoService<TariffPackageDto, Long>{

    @Autowired
    private TariffPackageRepository tariffPackageRepository;

    @Autowired
    private TariffPackageMapper mapper;

    @Override
    public TariffPackageDto save(TariffPackageDto dto) throws Exception {
//        Optional<TariffPackage> existing = tariffPackageRepository.findByName(dto.name());
//        if (existing.isPresent()) {
//            throw new Exception("Tariff package already exists!");
//        }
        TariffPackage saved = tariffPackageRepository.save(mapper.toEntity(dto));
        return mapper.toDto(saved);
    }

    @Override
    public TariffPackageDto getById(Long id) throws Exception {
        return tariffPackageRepository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new Exception("Tariff package not found"));
    }

    @Override
    public TariffPackageDto update(TariffPackageDto dto) throws Exception {
        TariffPackage existing = tariffPackageRepository.findById(dto.id())
                .orElseThrow(() -> new Exception("Tariff package not found"));

        mapper.updateEntityFromDto(dto, existing);

        return mapper.toDto(tariffPackageRepository.save(existing));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        TariffPackage tariff = tariffPackageRepository.findById(id)
                .orElseThrow(() -> new Exception("Tariff package not found"));
        tariffPackageRepository.delete(tariff);
    }

    @Override
    public List<TariffPackageDto> getAll() {
        return tariffPackageRepository.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
    
     public List<TariffPackageDto> saveAll(List<TariffPackageDto> dtos) {
        List<TariffPackage> entities = mapper.toEntityList(dtos);
        List<TariffPackage> saved = tariffPackageRepository.saveAll(entities);
        return mapper.toDtoList(saved);
    }
}
