package com.HospitalProject.Hospital.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import com.HospitalProject.Hospital.HospitalEntity.HospitalEntity;
import com.HospitalProject.Hospital.Service.HospitalService;
@RestController
@RequestMapping("/hospital")
public class HospitalController 
{
	 @Autowired
	HospitalService hospitalService;

    @PostMapping("/save")
    public HospitalEntity saveHospital(@RequestBody HospitalEntity hospital)
    {
        return hospitalService.saveHospital(hospital);
    }
	

}
