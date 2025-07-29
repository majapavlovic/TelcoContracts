/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package fon.idiom.dto;

import fon.idiom.model.CustomerType;

/**
 *
 * @author User
 */
public record CustomerDto(
        Long customerId,
        String jmbg,
        String mbr,
        String name,
        String surname,
        String companyName,
        String email,
        String phoneNumber,
        String address,
        CustomerType customerType) {

}
