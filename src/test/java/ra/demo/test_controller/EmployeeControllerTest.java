package ra.demo.test_controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import ra.demo.model.entity.Employee;
import ra.demo.service.EmployeeService;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;

@WebMvcTest
public class EmployeeControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("EmployeeController - Test Get mapping")
    void testEmployeeController_GetMapping() throws Exception {
        List<Employee> list = List.of(
                new Employee(1L,"Test 1",true, LocalDate.now(),"Address test", "Company test",20000000D),
                new Employee(2L,"Test 2",false, LocalDate.now(),"Address test", "Company test",15000000D),
                new Employee(3L,"Test 2",true, LocalDate.now(),"Address test", "Company test",18000000D),
                new Employee(4L,"Test 4",false, LocalDate.now(),"Address test", "Company test",12000000D)
        );

        Mockito.when(employeeService.getEmployees()).thenReturn(list);

        //Kiểm thử (then)
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/employees"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.data[0].empName").value("Test 1"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.data[1].empName").value("Test 2"));
    }

    @Test
    @DisplayName("EmployeeController - Test Post mapping")
    void testEmployeeController_PostMapping() throws Exception {
        Employee employee = new Employee(10L,"Nguyễn Văn Cường",true,LocalDate.of(2000,9,3),"Hà Nội","FPT Software",12000000D);
        Mockito.when(employeeService.insertEmployee(employee)).thenReturn(employee);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employee)))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.data.empName").value("Nguyễn Văn Cường"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.data.empId").value(10L));
    }
}
