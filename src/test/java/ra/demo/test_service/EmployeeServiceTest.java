package ra.demo.test_service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import ra.demo.model.entity.Employee;
import ra.demo.repository.EmployeeResporitory;
import ra.demo.service.impl.EmployeeServiceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
    @Mock
    private EmployeeResporitory employeeResporitory;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    @DisplayName("EmployeeService - Test get all")
    void testEmployeeService_GetAll(){
        List<Employee> list = List.of(
                new Employee(null,"Test 1",true, LocalDate.now(),"Address test", "Company test",20000000D),
                new Employee(null,"Test 2",false, LocalDate.now(),"Address test", "Company test",15000000D),
                new Employee(null,"Test 2",true, LocalDate.now(),"Address test", "Company test",18000000D),
                new Employee(null,"Test 4",false, LocalDate.now(),"Address test", "Company test",12000000D),
                new Employee(null,"Test 4",false, LocalDate.now(),"Address test", "Company test",8000000D)
        );

        //giả lập - khi gọi hàm findAll() của repo thì trả về 1 list
        Mockito.when(employeeResporitory.findAll()).thenReturn(list);

        //Then
        List<Employee> result = employeeService.getEmployees();

        assertNotNull(result);
        assertEquals(5, result.size());
    }

    @Test
    @DisplayName("EmployeeService - Test get by id")
    void testEmployeeService_getById(){
        Employee employee = new Employee(10L,"Nguyễn Văn Cường",true,LocalDate.of(2000,9,3),"Hà Nội","FPT Software",12000000D);

        Mockito.when(employeeResporitory.findById(10L)).thenReturn(Optional.of(employee));

        Employee result = employeeService.getEmployeeById(10L);

        assertEquals("Nguyễn Văn Cường",result.getEmpName());
        assertEquals(employee.getEmpId(), result.getEmpId());
        Mockito.verify(employeeResporitory, Mockito.times(1)).findById(10L);
    }

    @Test
    @DisplayName("EmployeeService - Test update")
    void testEmployeeService_updateEmployee(){
        Employee employee = new Employee(10L,"Nguyễn Văn Cường",true,LocalDate.of(2000,9,3),"Hà Nội","FPT Software",12000000D);
        Employee employeeUpdateReturn = new Employee(10L,"Nguyễn Mạnh Quân",true,LocalDate.of(2001,11,22),"Hải Phòng","Rikkei Soft",18000000D);
        //giả lập
        Mockito.when(employeeResporitory.findById(10L)).thenReturn(Optional.of(employee));
        Mockito.when(employeeResporitory.save(Mockito.any(Employee.class))).thenReturn(employeeUpdateReturn);

        Employee employeeUpdate = new Employee(null,"Nguyễn Mạnh Quân",true,LocalDate.of(2001,11,22),"Hải Phòng","Rikkei Soft",18000000D);
        Employee result = employeeService.updateEmployee(10L, employeeUpdate);

        assertEquals(employeeUpdateReturn.getEmpId(),result.getEmpId());
        assertEquals(employeeUpdateReturn.getBirthday(),result.getBirthday());
        assertEquals(employeeUpdateReturn.getGender(),result.getGender());
        assertEquals(employeeUpdateReturn.getCompany(),result.getCompany());
        assertEquals(employeeUpdateReturn.getEmpName(),result.getEmpName());
    }
}
