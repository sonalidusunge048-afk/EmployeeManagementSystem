package com.ems.service;

import com.ems.dto.EmployeeDto;
import com.ems.entity.Employee;
import com.ems.exception.APIException;
import com.ems.exception.ResourceNotFoundException;
import com.ems.repository.EmployeeRepository;
import com.ems.service.impl.EmployeeServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTests {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private Employee employee;
    private EmployeeDto employeeDto;

    @BeforeEach
    public void setup() {
        employee = new Employee(1L, "John Doe", "john.doe@example.com", "Engineering", "Developer", 85000.0,
                LocalDate.of(2023, 1, 15));

        employeeDto = new EmployeeDto();
        employeeDto.setId(1L);
        employeeDto.setName("John Doe");
        employeeDto.setEmail("john.doe@example.com");
        employeeDto.setDepartment("Engineering");
        employeeDto.setPosition("Developer");
        employeeDto.setSalary(85000.0);
        employeeDto.setDateOfJoining(LocalDate.of(2023, 1, 15));
    }

    @DisplayName("Test for addEmployee method")
    @Test
    public void givenEmployeeDto_whenAddEmployee_thenReturnEmployeeDto() {
        given(employeeRepository.existsByEmail(employeeDto.getEmail())).willReturn(false);
        given(employeeRepository.save(any(Employee.class))).willReturn(employee);

        EmployeeDto savedDto = employeeService.addEmployee(employeeDto);

        assertThat(savedDto).isNotNull();
        assertThat(savedDto.getId()).isEqualTo(1L);
        assertThat(savedDto.getEmail()).isEqualTo("john.doe@example.com");
        verify(employeeRepository, times(1)).save(any(Employee.class));
    }

    @DisplayName("Test for addEmployee method which throws Email Already Existing Exception")
    @Test
    public void givenExistingEmail_whenAddEmployee_thenThrowsAPIException() {
        given(employeeRepository.existsByEmail(employeeDto.getEmail())).willReturn(true);

        assertThrows(APIException.class, () -> employeeService.addEmployee(employeeDto));
        verify(employeeRepository, never()).save(any(Employee.class));
    }

    @DisplayName("Test for getEmployeeById method")
    @Test
    public void givenEmployeeId_whenGetEmployeeById_thenReturnEmployeeDto() {
        given(employeeRepository.findById(1L)).willReturn(Optional.of(employee));

        EmployeeDto foundDto = employeeService.getEmployeeById(1L);

        assertThat(foundDto).isNotNull();
        assertThat(foundDto.getName()).isEqualTo("John Doe");
    }

    @DisplayName("Test for getEmployeeById method throwing Exception when ID not found")
    @Test
    public void givenNonExistingEmployeeId_whenGetEmployeeById_thenThrowsException() {
        given(employeeRepository.findById(2L)).willReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> employeeService.getEmployeeById(2L));
    }

    @DisplayName("Test for updateEmployee method")
    @Test
    public void givenEmployeeDto_whenUpdateEmployee_thenReturnUpdatedEmployeeDto() {
        given(employeeRepository.findById(1L)).willReturn(Optional.of(employee));
        given(employeeRepository.save(any(Employee.class))).willReturn(employee);

        employeeDto.setName("John Smith");
        EmployeeDto updatedDto = employeeService.updateEmployee(1L, employeeDto);

        assertThat(updatedDto).isNotNull();
        assertThat(updatedDto.getName()).isEqualTo("John Smith");
    }

    @DisplayName("Test for deleteEmployee method")
    @Test
    public void givenEmployeeId_whenDeleteEmployee_thenSuccess() {
        given(employeeRepository.findById(1L)).willReturn(Optional.of(employee));
        willDoNothing().given(employeeRepository).delete(employee);

        employeeService.deleteEmployee(1L);

        verify(employeeRepository, times(1)).delete(employee);
    }
}
