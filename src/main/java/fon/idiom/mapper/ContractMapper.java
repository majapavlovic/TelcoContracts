/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fon.idiom.mapper;

import fon.idiom.dto.AddOnDto;
import fon.idiom.dto.ContractDto;
import fon.idiom.dto.FullContractAddOnDto;
import fon.idiom.dto.FullContractDto;
import fon.idiom.model.Contract;
import fon.idiom.model.ContractAddOn;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

/**
 *
 * @author User
 */
@Mapper(componentModel = "spring")
public interface ContractMapper {

    @Mapping(source = "customer.customerId", target = "customerId")
    @Mapping(source = "tariffPackage.id", target = "tariffPackageId")
    @Mapping(target = "addOns", ignore = true) 
    ContractDto toDto(Contract entity);

    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "tariffPackage", ignore = true)
    Contract toEntity(ContractDto dto);

    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "tariffPackage", ignore = true)
    void updateEntityFromDto(ContractDto dto, @MappingTarget Contract entity);
    
    
    @Mapping(source = "customer", target = "customer")
    @Mapping(source = "tariffPackage", target = "tariffPackage")
    FullContractDto contractToFullDto(Contract contract);
    

    @Named("contractAddOnToFullDto")
    default List<FullContractAddOnDto> mapAddOns(List<ContractAddOn> list) {
        if (list == null) return null;
        return list.stream()
                .map(addOn -> new FullContractAddOnDto(
                        addOn.getActivationDate(),
                        new AddOnDto(
                                addOn.getAddOn().getId(),
                                addOn.getAddOn().getName(),
                                addOn.getAddOn().getDescription(),
                                addOn.getAddOn().getAdditionalFee()
                        )
                ))
                .toList();
    }
}
