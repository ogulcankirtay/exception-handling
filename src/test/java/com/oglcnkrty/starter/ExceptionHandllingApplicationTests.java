package com.oglcnkrty.starter;

import com.oglcnkrty.service.IEmployeeService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class ExceptionHandllingApplicationTests {
    @Autowired
    private IEmployeeService employeeService;

    @BeforeEach
    public void beforeEach() {
        System.out.println("before each worked...");
    }

    @Test
    public void testFindEmployeeById() {
        assertNotNull(employeeService.findEmployeeById(1L));

    }

    @AfterEach
    public void afterEach() {
        System.out.println("after each worked...");
    }
}
