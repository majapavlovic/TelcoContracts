/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fon.idiom.mapper;

import fon.idiom.dto.AddOnDto;
import fon.idiom.model.AddOn;
import org.mapstruct.Mapper;

/**
 *
 * @author User
 */
@Mapper(componentModel = "spring")
public interface AddOnMapper {
    AddOnDto toDto(AddOn entity);
    AddOn toEntity(AddOnDto dto);
}
