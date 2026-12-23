
package com.hotel.service;

import com.hotel.model.Customer;
import com.hotel.repository.CustomerRepository;

import java.sql.SQLException;
import java.util.List;

public class CustomerService {

    private final CustomerRepository customerRepository =
            new CustomerRepository();

    // Register customer after validation
    public void registerCustomer(Customer customer)
            throws SQLException {

        validateCustomerDetails(customer);
        customerRepository.addCustomer(customer);
    }

    // Get all customers
    public List<Customer> getAllCustomers() throws SQLException {
        return customerRepository.getAllCustomers();
    }

    // Update customer after validation
    public void updateCustomer(Customer customer)
            throws SQLException {

        if (customer.getCustomerId() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid customer ID."
            );
        }

        if (!customerRepository.customerExists(
                customer.getCustomerId())) {
            throw new IllegalArgumentException(
                    "Customer not found."
            );
        }

        validateCustomerDetails(customer);

        customerRepository.updateCustomer(customer);
    }

    // Validate customer details
    private void validateCustomerDetails(Customer customer) {

        if (customer.getName() == null ||
                customer.getName().isBlank()) {
            throw new IllegalArgumentException(
                    "Customer name cannot be empty."
            );
        }

        if (customer.getEmail() == null ||
                !customer.getEmail().contains("@")) {
            throw new IllegalArgumentException(
                    "Enter a valid email address."
            );
        }

        if (customer.getPhone() == null ||
                !customer.getPhone().matches("\\d{10}")) {
            throw new IllegalArgumentException(
                    "Phone number must contain 10 digits."
            );
        }
    }

    // Delete customer safely
    public void deleteCustomer(int customerId) throws SQLException {

        if (customerId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid customer ID."
            );
        }

        if (!customerRepository.customerExists(customerId)) {
            throw new IllegalArgumentException(
                    "Customer not found."
            );
        }

        // Prevent deletion if booking records exist
        if (customerRepository.hasBookings(customerId)) {
            throw new IllegalArgumentException(
                    "Cannot delete customer because booking records exist."
            );
        }

        customerRepository.deleteCustomer(customerId);
    }

}
