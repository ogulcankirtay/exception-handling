package com.oglcnkrty.controller.impl;

import com.oglcnkrty.controller.RestBaseController;
import com.oglcnkrty.controller.RestEmployeeController;
import com.oglcnkrty.dto.DtoEmployee;
import com.oglcnkrty.model.RootEntity;
import com.oglcnkrty.service.IEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/rest/api/employee")
@RestController
public class RestEmployeeControllerImpl extends RestBaseController implements RestEmployeeController {

    @Autowired
    private IEmployeeService employeeService;

    @GetMapping("/list/{id}")
    @Override
    public RootEntity<DtoEmployee> getEmployeeById(@PathVariable(value = "id") Long id) {
        return  ok(employeeService.findEmployeeById(id));
    }
}
