/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fon.idiom.serviceImpl;

import fon.idiom.dto.CustomerDto;
import fon.idiom.mapper.CustomerMapper;
import fon.idiom.model.Customer;
import fon.idiom.repository.CustomerRepository;
import fon.idiom.service.TelcoService;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author User
 */
@Service
public class CustomerServiceImpl implements TelcoService<CustomerDto, Long> {

    @Autowired
    private CustomerMapper mapper;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public CustomerDto save(CustomerDto t) throws Exception {
        Optional<Customer> existingJmbg = customerRepository.findByJmbg(t.jmbg());
        Optional<Customer> existingMbr = customerRepository.findByMbr(t.mbr());

        if (existingJmbg.isPresent() || existingMbr.isPresent()) {
            throw new Exception("Customer already exists!");
        }
        Customer cust = customerRepository.save(mapper.toEntity(t));
        return mapper.toDto(cust);
    }

    @Override
    public CustomerDto getById(Long id) throws Exception {
        return customerRepository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new Exception("Customer not found"));
    }

    @Override
    public CustomerDto update(CustomerDto t) throws Exception {
        Customer existing = customerRepository.findById(t.customerId())
                .orElseThrow(() -> new Exception("Customer not found"));

        mapper.updateEntityFromDto(t, existing);

        return mapper.toDto(customerRepository.save(existing));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new Exception("Customer not found"));
        customerRepository.delete(customer);
    }

    @Override
    public List<CustomerDto> getAll() {
        return customerRepository.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

}
