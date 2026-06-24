package com.HospitalProject.Hospital.Service;

import com.HospitalProject.Hospital.Repository.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.HospitalProject.Hospital.HospitalEntity.HospitalEntity;

@Service
public class HospitalService {
	@Autowired
	HospitalRepository hospitalRepo;
	
	public HospitalEntity saveHospital(HospitalEntity hospital) {
		return hospitalRepo.save(hospital);
	}
	
	// ADD THIS METHOD TO RETRIEVE DATA FOR DOCTORAPP
	public HospitalEntity findHospitalById(Integer id) {
		return hospitalRepo.findById(id).orElse(null);
	}
}