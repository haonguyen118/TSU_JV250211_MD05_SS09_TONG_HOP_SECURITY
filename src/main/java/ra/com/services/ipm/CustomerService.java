package ra.com.services.ipm;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ra.com.model.constant.ROLE;
import ra.com.model.dto.customerDto.CustomerDtoRegister;
import ra.com.model.entity.Customer;
import ra.com.repositories.ICustomerRepository;
import ra.com.services.ICustomerService;

@Service
@RequiredArgsConstructor
public class CustomerService implements ICustomerService {

    private final ICustomerRepository customerRepository;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();


    public Customer register(CustomerDtoRegister customerDtoRegister) {

        Customer customer = customerRepository.findByEmail(customerDtoRegister.getEmail()).orElse(null);
        if (customer != null) {
            return null;
        } else {
            Customer newCustomer = new Customer();
            newCustomer.setName(customerDtoRegister.getName());
            newCustomer.setEmail(customerDtoRegister.getEmail());
            newCustomer.setPassword(passwordEncoder.encode(customerDtoRegister.getPassword()));
            newCustomer.setPhoneNumber(String.valueOf(customerDtoRegister.getPhoneNumber()));
            newCustomer.setRole(ROLE.ROLE_USER);
            customerRepository.save(newCustomer);
            return newCustomer;
        }
    }

    public Customer updatePassword(Customer customer, String oldPassword, String newPassword, String confirmPassword) {
        if(customer != null){
            // kiểm tra thông tin và cập  nhật mật khẩu
            if(passwordEncoder.matches(oldPassword, customer.getPassword()) && newPassword.equals(confirmPassword)){
                customer.setPassword(passwordEncoder.encode(newPassword));
                customerRepository.save(customer);
                return customer;
            }else {
                throw new IllegalArgumentException("Mật khẩu cũ không đúng hoặc mật khẩu mới không trùng khớp với mật khẩu xác nhận");
            }
        }
        throw new IllegalArgumentException("Tài  khoản không tồn tai. Vui lòng đăng ký");
    }
}
