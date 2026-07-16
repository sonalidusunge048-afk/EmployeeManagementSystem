package com.ems.repository;

import com.ems.entity.Employee;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeRepositoryTests {

    @Mock
    private EmployeeRepository employeeRepository;

    @DisplayName("Test findById in EmployeeRepository")
    @Test
    public void givenEmployeeObject_whenFindById_thenReturnEmployeeObject() {
        // Arrange
        Employee employee = new Employee(1L, "Alice Brown", "alice.brown@example.com", "Marketing", "Lead", 95000.0,
                LocalDate.of(2022, 5, 20));
        given(employeeRepository.findById(1L)).willReturn(Optional.of(employee));

        // Act
        Optional<Employee> foundEmployeeOpt = employeeRepository.findById(1L);

        // Assert
        assertThat(foundEmployeeOpt).isPresent();
        Employee foundEmployee = foundEmployeeOpt.get();
        assertThat(foundEmployee.getName()).isEqualTo("Alice Brown");
        assertThat(foundEmployee.getEmail()).isEqualTo("alice.brown@example.com");
        verify(employeeRepository, times(1)).findById(1L);
    }

    @DisplayName("Test existsByEmail in EmployeeRepository")
    @Test
    public void givenEmail_whenExistsByEmail_thenReturnTrue() {
        // Arrange
        String email = "alice.brown@example.com";
        given(employeeRepository.existsByEmail(email)).willReturn(true);

        // Act
        boolean exists = employeeRepository.existsByEmail(email);

        // Assert
        assertThat(exists).isTrue();
        verify(employeeRepository, times(1)).existsByEmail(email);
    }
}
