package com.oglcnkrty.service;


import com.oglcnkrty.dto.DtoEmployee;

public interface IEmployeeService {

    public DtoEmployee findEmployeeById(Long id);
}
