/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package fon.idiom.dto;

/**
 *
 * @author User
 */
public record TariffPackageDto(
        Long id,
        String name,
        Double monthlyFee,
        int dataInGB,
        int callMinutes,
        int smsCount) {

}
