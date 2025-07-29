/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fon.idiom.service;

import java.util.List;

/**
 *
 * @author User
 */
public interface TelcoService<Dto, Id> {

    Dto save(Dto t) throws Exception;

    Dto getById(Id id) throws Exception;

    Dto update(Dto t) throws Exception;

    void deleteById(Id id) throws Exception;

    List<Dto> getAll();
}
