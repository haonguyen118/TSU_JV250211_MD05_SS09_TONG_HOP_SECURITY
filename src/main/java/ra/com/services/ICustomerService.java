package ra.com.services;

import ra.com.model.dto.customerDto.CustomerDtoRegister;
import ra.com.model.entity.Customer;

public interface ICustomerService {
    Customer register(CustomerDtoRegister customerDtoRegister);


}
