package ra.demo.test_repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import ra.demo.model.entity.Employee;
import ra.demo.repository.EmployeeResporitory;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
public class EmployeeRepositoryTest {
    @Autowired
    private EmployeeResporitory employeeResporitory;

    @BeforeEach
    void setUp(){
        List<Employee> list = List.of(
          new Employee(null,"Test 1",true, LocalDate.now(),"Address test", "Company test",20000000D),
          new Employee(null,"Test 2",false, LocalDate.now(),"Address test", "Company test",15000000D),
          new Employee(null,"Test 2",true, LocalDate.now(),"Address test", "Company test",18000000D),
          new Employee(null,"Test 4",false, LocalDate.now(),"Address test", "Company test",12000000D)
        );
        employeeResporitory.saveAllAndFlush(list);
    }

    @Test
    @DisplayName("EmployeeRepository - Test find all")
    void testEmployeeRepo_FindAll(){
        List<Employee> result = employeeResporitory.findAll();

        assertEquals(4, result.size());
    }

    @Test
    @DisplayName("EmployeeRepository - Test save")
    void testEmployeeRepo_Save(){
        Employee employee = new Employee(null,"Test save",true,LocalDate.now(),"Test save address","Test save",1000D);

        Employee result = employeeResporitory.save(employee);

        assertNotNull(result);
        assertEquals("Test save",result.getEmpName());
        assertEquals("Test save address", result.getAddress());
    }

    @Test
    @DisplayName("EmployeeRepository - Test get employee by name")
    void testEmployeeRepo_FindByName(){
        List<Employee> result = employeeResporitory.getEmployeesByEmpNameContaining("2");
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Test 2", result.getFirst().getEmpName());
    }
}
