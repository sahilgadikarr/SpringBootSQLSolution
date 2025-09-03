package com.example.sqlsolution.util;

public class SqlSolver {

    public static String solve(String regNo) {
        int lastTwo = Integer.parseInt(regNo.replaceAll("\\D+", "")) % 100;

        if (lastTwo % 2 == 0) {
            // Even → Question 2
            return "SELECT \n" +
                    "    e1.EMP_ID,\n" +
                    "    e1.FIRST_NAME,\n" +
                    "    e1.LAST_NAME,\n" +
                    "    d.DEPARTMENT_NAME,\n" +
                    "    COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT\n" +
                    "FROM EMPLOYEE e1\n" +
                    "JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID\n" +
                    "LEFT JOIN EMPLOYEE e2 \n" +
                    "    ON e1.DEPARTMENT = e2.DEPARTMENT\n" +
                    "   AND e2.DOB > e1.DOB\n" +
                    "GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME\n" +
                    "ORDER BY e1.EMP_ID DESC;";  // TODO: Replace with actual SQL answer
        } else {
            // Odd → Question 1
            return "SELECT \n" +
                    "    p.AMOUNT AS SALARY,\n" +
                    "    CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME,\n" +
                    "    TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE,\n" +
                    "    d.DEPARTMENT_NAME\n" +
                    "FROM PAYMENTS p\n" +
                    "JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID\n" +
                    "JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID\n" +
                    "WHERE DAY(p.PAYMENT_TIME) <> 1\n" +
                    "ORDER BY p.AMOUNT DESC\n" +
                    "LIMIT 1;\n";  // TODO: Replace with actual SQL answer
        }
    }
}
