package com.entelens.employee.service;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.entelens.employee.entity.Employee;
import com.entelens.employee.entity.SalesPerson;

@Service
public class FileReaderService {

    public List<Employee> readTextOrCsv(InputStream is) throws Exception {
        List<Employee> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            br.readLine(); // skip header

            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");

                if ("SALESPERSON".equals(d[6])) {
                    SalesPerson sp = new SalesPerson("EMP123459", "Jill", "Marie", "Smith", 60000.0, true, 3000);
                    sp.setCommission(Double.valueOf(d[7]));
                    mapCommon(sp, d);
                    list.add(sp);
                } else {
                    Employee e = new Employee("EMP123457", "Jill", "Marie", "Smith", 60000.0, true);
                    mapCommon(e, d);
                    list.add(e);
                }
            }
        }
        return list;
    }

    private void mapCommon(Employee e, String[] d) {
        e.setEmployeeId(String.valueOf(d[0]));
        e.setFirstName(d[1]);
        e.setMiddleName(d[2]);
        e.setLastName(d[3]);
        e.setSalary(Double.valueOf(d[4]));
        e.setAppraisalFlag(Boolean.valueOf(d[5]));
    }
}
