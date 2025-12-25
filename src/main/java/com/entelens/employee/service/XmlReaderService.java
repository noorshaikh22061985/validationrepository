package com.entelens.employee.service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilderFactory;

import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.entelens.employee.entity.Employee;

@Service
public class XmlReaderService {

    public List<Employee> readXml(InputStream is) throws Exception {
        List<Employee> list = new ArrayList<>();

        Document doc = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder().parse(is);

        NodeList nodes = doc.getElementsByTagName("employee");

        for (int i = 0; i < nodes.getLength(); i++) {
            Element e = (Element) nodes.item(i);

            Employee emp = new Employee("EMP123458", "Jill", "Marie", "Smith", 60000.0, true);
            emp.setEmployeeId(String.valueOf(e.getElementsByTagName("id").item(0).getTextContent()));
            emp.setFirstName(e.getElementsByTagName("firstName").item(0).getTextContent());
            emp.setMiddleName(e.getElementsByTagName("middleName").item(0).getTextContent());
            emp.setLastName(e.getElementsByTagName("lastName").item(0).getTextContent());
            emp.setSalary(Double.valueOf(e.getElementsByTagName("salary").item(0).getTextContent()));
            emp.setAppraisalFlag(Boolean.valueOf(e.getElementsByTagName("appraisalFlag").item(0).getTextContent()));

            list.add(emp);
        }
        return list;
    }
}
