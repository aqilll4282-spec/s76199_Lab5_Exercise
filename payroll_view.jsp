<%-- 
    Document   : payroll_view
    Created on : 12 May 2026, 4:51:53 pm
    Author     : aqill
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Employee Payroll Display</title>

        <style>
            body{
                font-family: Arial;
            }

            table{
                border-collapse: collapse;
                width: 80%;
                margin: auto;
            }

            th, td{
                border: 1px solid black;
                padding: 10px;
                text-align: center;
            }

            th{
                background-color: lightblue;
            }

            h2{
                text-align: center;
            }
        </style>

    </head>

    <body>

        <h2>Employee Payroll List</h2>

        <table>
            <tr>
                <th>Employee ID</th>
                <th>Name</th>
                <th>Department</th>
                <th>Basic Salary (RM)</th>
                <th>Status</th>
            </tr>

            <c:forEach var="emp" items="${employeeList}">

                <tr>
                    <td>${emp.empId}</td>
                    <td>${emp.name}</td>
                    <td>${emp.department}</td>
                    <td>${emp.basicSalary}</td>

                    <td>
                        <c:choose>

                            <c:when test="${emp.basicSalary >= 3000}">
                                Senior
                            </c:when>

                            <c:otherwise>
                                Junior
                            </c:otherwise>

                        </c:choose>
                    </td>

                </tr>

            </c:forEach>

        </table>

    </body>
</html>
