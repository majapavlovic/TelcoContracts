/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fon.idiom.repository;

import fon.idiom.model.TariffPackage;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author User
 */
public interface TariffPackageRepository  extends JpaRepository<TariffPackage, Long>{
            Optional<TariffPackage> findByName(String name);

}
