/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fon.idiom.mapper;

import fon.idiom.dto.TariffPackageDto;
import fon.idiom.model.TariffPackage;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 *
 * @author User
 */
@Mapper(componentModel = "spring")
public interface TariffPackageMapper {

    TariffPackageDto toDto(TariffPackage entity);

    TariffPackage toEntity(TariffPackageDto dto);
    
    List<TariffPackage> toEntityList(List<TariffPackageDto> dtos);
    List<TariffPackageDto> toDtoList(List<TariffPackage> entities);

    void updateEntityFromDto(TariffPackageDto dto, @MappingTarget TariffPackage entity);

}
