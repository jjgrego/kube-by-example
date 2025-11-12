package com.jjgrego.brewery.mappers;

import com.jjgrego.brewery.domain.Customer;
import com.jjgrego.brewery.model.CustomerDto;
import org.mapstruct.Mapper;

/**
 * Created by jt on 2019-05-25.
 */
@Mapper
public interface CustomerMapper {

    Customer customerDtoToCustomer(CustomerDto dto);

    CustomerDto customerToCustomerDto(Customer customer);
}
