/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fon.idiom.repository;

import fon.idiom.model.ContractAddOn;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author User
 */
public interface ContractAddOnRepository extends JpaRepository<ContractAddOn, Long> {

    List<ContractAddOn> findByContractId(Long contractId);

}
