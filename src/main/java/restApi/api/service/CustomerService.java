package restApi.api.service;

import restApi.api.model.Customer;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import restApi.api.mapper.CustomerMapper;
import restApi.api.dto.CustomerDto;
import restApi.api.repository.CustomerRepository;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public List<CustomerDto> getAll(){
        return customerMapper.toDtoList(customerRepository.findAll());
    }
    public CustomerDto getById(Long id){
        return customerRepository.findById(id)
                .map(customerMapper::toDto)
                .orElse(null);
    }
    public void addCustomer(CustomerDto customerDto){
        Customer customer = customerMapper.toEntity(customerDto);
        customerRepository.save(customer);
    }
    public void updateCustomer(Long id, CustomerDto customerDto) {
        Customer updateCustomer = customerRepository.findById(id).orElse(null);

        if (updateCustomer != null) {
            updateCustomer.setName(customerDto.getName());
            updateCustomer.setEmail(customerDto.getEmail());

            customerRepository.save(updateCustomer);
        }
    }
    public void deleteCustomer(Long id){
        customerRepository.deleteById(id);
    }

}
