package restApi.api.mapper;

import org.mapstruct.Mapper;
import restApi.api.dto.CustomerDto;
import restApi.api.model.Customer;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDto toDto(Customer customer);
    Customer toEntity(CustomerDto customerDto);
    List<CustomerDto> toDtoList(List<Customer> customerList);
}
