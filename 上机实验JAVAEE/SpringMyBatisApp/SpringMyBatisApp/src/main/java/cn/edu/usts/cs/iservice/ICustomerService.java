package cn.edu.usts.cs.iservice;

import cn.edu.usts.cs.model.Customer;

public interface ICustomerService {
    public void addCustomer(Customer customer);
    public Customer findCustomerById(Integer id);
}
