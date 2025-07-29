/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package fon.idiom.dto;

import java.time.LocalDate;

/**
 *
 * @author User
 */
public record FullContractAddOnDto(
        LocalDate activationDate,
        AddOnDto addOn
) {}

