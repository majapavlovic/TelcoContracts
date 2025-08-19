/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package fon.idiom.dto;

import fon.idiom.model.ContractStatus;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author User
 */
public record ContractDto(
        Long id,
        Long customerId,
        Long tariffPackageId,
        LocalDate startDate,
        LocalDate endDate,
        ContractStatus status, 
        List<Long> addOns
        ) {

}
