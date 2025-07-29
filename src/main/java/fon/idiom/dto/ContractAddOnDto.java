/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.idiom.dto;

import fon.idiom.model.AddOn;
import java.time.LocalDate;

/**
 *
 * @author User
 */
public record ContractAddOnDto(
        Long id,
        Long contractId,
        AddOn addOn,
        LocalDate activationDate) {

}
