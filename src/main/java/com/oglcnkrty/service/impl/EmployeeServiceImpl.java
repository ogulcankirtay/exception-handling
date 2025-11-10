package com.oglcnkrty.service.impl;

import com.oglcnkrty.dto.DtoDepartment;
import com.oglcnkrty.dto.DtoEmployee;
import com.oglcnkrty.exception.BaseException;
import com.oglcnkrty.exception.ErrorMessage;
import com.oglcnkrty.exception.MessageType;
import com.oglcnkrty.model.Employee;
import com.oglcnkrty.repository.EmployeeRepository;
import com.oglcnkrty.service.IEmployeeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmployeeServiceImpl implements IEmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public DtoEmployee findEmployeeById(Long id) {
        Optional<Employee> optional = employeeRepository.findById(id);
        DtoEmployee response = new DtoEmployee();
        DtoDepartment responseDepartment = new DtoDepartment();
        if (optional.isPresent()) {
            BeanUtils.copyProperties(optional.get(), response);
            BeanUtils.copyProperties(optional.get().getDepartment(), responseDepartment);
            response.setDepartment(responseDepartment);
            return response;
        } else {
            throw new BaseException(new ErrorMessage(MessageType.No_Record_Exists, id.toString()));
        }

    }
}
