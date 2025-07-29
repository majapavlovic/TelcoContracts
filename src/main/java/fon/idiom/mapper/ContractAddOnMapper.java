/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fon.idiom.mapper;

import fon.idiom.dto.ContractAddOnDto;
import fon.idiom.model.ContractAddOn;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 *
 * @author User
 */
@Mapper(componentModel = "spring")
public interface ContractAddOnMapper {

    @Mapping(target = "contractId", source = "contract.id")
    ContractAddOnDto toDto(ContractAddOn entity);

    @Mapping(target = "contract.id", source = "contractId")
    ContractAddOn toEntity(ContractAddOnDto dto);
    
    
    
}
