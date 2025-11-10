package com.oglcnkrty.controller;

import com.oglcnkrty.dto.DtoEmployee;
import com.oglcnkrty.model.RootEntity;


public interface RestEmployeeController {

    public RootEntity<DtoEmployee> getEmployeeById(Long id);
}
