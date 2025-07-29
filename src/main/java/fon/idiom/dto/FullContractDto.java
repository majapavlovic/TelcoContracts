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
public record FullContractDto(Long id,
        LocalDate startDate,
        LocalDate endDate,
        ContractStatus status,
        CustomerDto customer,
        TariffPackageDto tariffPackage,
        List<FullContractAddOnDto> addOns) {

}
