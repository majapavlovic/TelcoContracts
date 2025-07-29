/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fon.idiom.mapper;

import fon.idiom.dto.CustomerDto;
import fon.idiom.model.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 *
 * @author User
 */
@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerDto toDto(Customer entity);

    Customer toEntity(CustomerDto dto);

    void updateEntityFromDto(CustomerDto dto, @MappingTarget Customer entity);
}
