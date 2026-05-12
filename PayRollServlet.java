/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.controller;

/**
 *
 * @author aqill
 */


import com.lab.bean.Employee;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/PayRollServlet")
public class PayRollServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ArrayList<Employee> list = new ArrayList<>();

        // Employee 1
        Employee e1 = new Employee();
        e1.setEmpId("E001");
        e1.setName("Ali");
        e1.setDepartment("IT");
        e1.setBasicSalary(4500);

        // Employee 2
        Employee e2 = new Employee();
        e2.setEmpId("E002");
        e2.setName("Aminah");
        e2.setDepartment("HR");
        e2.setBasicSalary(2800);

        // Employee 3
        Employee e3 = new Employee();
        e3.setEmpId("E003");
        e3.setName("Siti");
        e3.setDepartment("Finance");
        e3.setBasicSalary(3200);

        // Employee 4
        Employee e4 = new Employee();
        e4.setEmpId("E004");
        e4.setName("John");
        e4.setDepartment("Marketing");
        e4.setBasicSalary(2500);

        // Employee 5
        Employee e5 = new Employee();
        e5.setEmpId("E005");
        e5.setName("Kumar");
        e5.setDepartment("Sales");
        e5.setBasicSalary(5000);

        // Add employees into list
        list.add(e1);
        list.add(e2);
        list.add(e3);
        list.add(e4);
        list.add(e5);

        // Share data to JSP
        request.setAttribute("employeeList", list);

        // Forward to JSP
        request.getRequestDispatcher("payroll_view.jsp")
               .forward(request, response);
    }
}
