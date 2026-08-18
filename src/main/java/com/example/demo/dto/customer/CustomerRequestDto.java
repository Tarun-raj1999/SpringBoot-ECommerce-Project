package com.example.demo.dto.customer;

import com.example.demo.entity.enums.CustomerStatus;
import jakarta.validation.constraints.*;

public class CustomerRequestDto {
    @NotBlank(message = "Name is required")
    @Size(max = 80)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 100)
    private String password;

    @Pattern(regexp = "^[0-9+ -]{7,20}$", message = "Invalid phone number")
    private String phone;

    @Size(max = 255)
    private String address;

    private CustomerStatus status = CustomerStatus.ACTIVE;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public CustomerStatus getStatus() { return status; }
    public void setStatus(CustomerStatus status) { this.status = status; }
}
