package com.nt.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nt.cntrl.EmployeeController;
import com.nt.entity.Employee;
import com.nt.service.EmployeeService;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService service;

    @Autowired
    private ObjectMapper objectMapper;

    // ================== ✅ POSITIVE TESTS ==================

    @Test
    public void testSaveEmployee() throws Exception {
    	Employee emp = new Employee(1, "John", 2345678798L);

        Mockito.when(service.save(Mockito.any(Employee.class))).thenReturn(emp);

        mockMvc.perform(post("/employee")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(emp)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"));
    }

    @Test
    public void testGetAllEmployees() throws Exception {
        List<Employee> list = Arrays.asList(
                new Employee(1, "John", 50000),
                new Employee(2, "Jane", 60000)
        );

        Mockito.when(service.getAll()).thenReturn(list);

        mockMvc.perform(get("/employee"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    public void testGetEmployeeById() throws Exception {
        Employee emp = new Employee(1, "John", 50000);

        Mockito.when(service.getById(1)).thenReturn(emp);

        mockMvc.perform(get("/employee/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"));
    }

    @Test
    public void testUpdateEmployee() throws Exception {
        Employee emp = new Employee(1, "Updated", 70000);

        Mockito.when(service.update(Mockito.eq(1), Mockito.any(Employee.class)))
                .thenReturn(emp);

        mockMvc.perform(put("/employee/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(emp)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated"));
    }

    @Test
    public void testDeleteEmployee() throws Exception {

        Mockito.doNothing().when(service).delete(1);

        mockMvc.perform(delete("/employee/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Deleted successfully"));
    }

    // ================== ❌ NEGATIVE TESTS ==================

    // ❌ Employee not found (GET BY ID)
    @Test
    public void testGetEmployeeById_NotFound() throws Exception {

        Mockito.when(service.getById(1))
                .thenThrow(new RuntimeException("Employee not found"));

        mockMvc.perform(get("/employee/1"))
                .andExpect(status().isInternalServerError());
    }

    // ❌ Save failure
    @Test
    public void testSaveEmployee_Failure() throws Exception {

        Employee emp = new Employee(1, "John", 50000);

        Mockito.when(service.save(Mockito.any(Employee.class)))
                .thenThrow(new RuntimeException("Save failed"));

        mockMvc.perform(post("/employee")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(emp)))
                .andExpect(status().isInternalServerError());
    }

    // ❌ Update failure
    @Test
    public void testUpdateEmployee_NotFound() throws Exception {

        Employee emp = new Employee(1, "Updated", 70000);

        Mockito.when(service.update(Mockito.eq(1), Mockito.any(Employee.class)))
                .thenThrow(new RuntimeException("Employee not found"));

        mockMvc.perform(put("/employee/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(emp)))
                .andExpect(status().isInternalServerError());
    }

    // ❌ Delete failure
    @Test
    public void testDeleteEmployee_NotFound() throws Exception {

        Mockito.doThrow(new RuntimeException("Employee not found"))
                .when(service).delete(1);

        mockMvc.perform(delete("/employee/1"))
                .andExpect(status().isInternalServerError());
    }

    // ❌ Bad Request (Invalid JSON)
    @Test
    public void testSaveEmployee_BadRequest() throws Exception {

        mockMvc.perform(post("/employee")
                .contentType(MediaType.APPLICATION_JSON)
                .content(""))   // empty body
                .andExpect(status().isBadRequest());
    }
}