/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fon.idiom.repository;

import fon.idiom.model.Customer;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

/**
 *
 * @author User
 */
@Component
public interface CustomerRepository extends JpaRepository<Customer, Long>{
        Optional<Customer> findByJmbg(String jmbg);
        Optional<Customer> findByMbr(String mbr);


}
