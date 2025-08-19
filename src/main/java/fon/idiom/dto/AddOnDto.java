/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.idiom.dto;

import fon.idiom.model.ProvisionUnit;

/**
 *
 * @author User
 */
public record AddOnDto(
        Long id,
        String name,
        Double additionalFee,
        String description,
        Double amount,
        ProvisionUnit unit) {

}
