package com.HospitalProject.Hospital.HospitalEntity;

import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
@Entity
@Table(name="hospital")
public class HospitalEntity 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int hospitalId;
	
	@NotBlank
	@Size(min=3,max=50,message="pls enter the min 3 characters")
	private String hospitalName;
	
	@NotBlank
	@Size(min=3,max=50,message="pls enter the min 3 characters")
	private String hospitalLocation;

	public HospitalEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

	public HospitalEntity(String hospitalName,
            String hospitalLocation)
{
this.hospitalName = hospitalName;
this.hospitalLocation = hospitalLocation;
}

	public int getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(int hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getHospitalName() {
		return hospitalName;
	}

	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}

	public String getHospitalLocation() {
		return hospitalLocation;
	}

	public void setHospitalLocation(String hospitalLocation) {
		this.hospitalLocation = hospitalLocation;
	}
	
}

