/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fon.idiom.mapper;

import fon.idiom.dto.AddOnDto;
import fon.idiom.dto.ContractDto;
import fon.idiom.dto.FullContractDto;
import fon.idiom.model.AddOn;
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
    @Mapping(source = "contractAddOns", target = "addOns", qualifiedByName = "contractAddOnsToDto")
    FullContractDto contractToFullDto(Contract contract);

    @Named("contractAddOnsToDto")
    default List<AddOnDto> mapAddOns(List<ContractAddOn> contractAddOns) {
        if (contractAddOns == null) {
            return null;
        }

        return contractAddOns.stream()
                .map(addOn -> {
                    AddOn a = addOn.getAddOn();
                    return new AddOnDto(
                            a.getId(),
                            a.getName(),
                            a.getAdditionalFee(),
                            a.getDescription(),
                            a.getAmount(),
                            a.getUnit()
                    );
                })
                .toList();
    }

}
