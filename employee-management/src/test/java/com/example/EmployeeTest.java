package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    @Test
    void testEmployeeId() {

        Employee employee = new Employee(101, "Alex Morgan", "IT");

        assertEquals(101, employee.getEmployeeId());
    }

    @Test
    void testEmployeeName() {

        Employee employee = new Employee(101, "Alex Morgan", "IT");

        assertEquals("Alex Morgan", employee.getEmployeeName());
    }

    @Test
    void testEmployeeDepartment() {

        Employee employee = new Employee(101, "Alex Morgan", "IT");

        assertEquals("IT", employee.getDepartment());
    }
}
