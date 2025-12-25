package com.entelens.employee.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.springframework.context.ApplicationContext;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.entelens.employee.entity.Employee;
import com.entelens.employee.service.EmployeeService;
import com.entelens.employee.service.FileReaderService;
import com.entelens.employee.service.XmlReaderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @PostMapping
    public Employee createEmployee(@Valid @RequestBody Employee employee) {
        return employee;
    }
    
    private final EmployeeService service;
    private final FileReaderService fileService;
    private final XmlReaderService xmlService;

    public EmployeeController(EmployeeService service,
                              FileReaderService fileService,
                              XmlReaderService xmlService) {
        this.service = service;
        this.fileService = fileService;
        this.xmlService = xmlService;
    }
    
    @GetMapping("/all-endpoints")
    public Set<String> endpoints(ApplicationContext ctx) {
        return new TreeSet<>(Arrays.asList(ctx.getBeanDefinitionNames()));
    }


    @PostMapping(
    	    value = "/employees/upload",
    	    consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
    	    produces = MediaType.APPLICATION_JSON_VALUE
    	)
    public List<Employee> uploadTxtCsv(@RequestParam MultipartFile file) throws Exception {
        return service.saveAll(fileService.readTextOrCsv(file.getInputStream()));
    }

    @PostMapping("/upload/xml")
    public List<Employee> uploadXml(@RequestParam MultipartFile file) throws Exception {
        return service.saveAll(xmlService.readXml(file.getInputStream()));
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }
}
