package com.example.demo.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HrLeaveBalanceDto {

	  private String employeeCode;
	    private String employeeName;

	    private Double sickLeave;
	    private Double casualLeave;
	    private Double earnedLeave;
	    private Double maternityLeave;
	    private Double lop;
}