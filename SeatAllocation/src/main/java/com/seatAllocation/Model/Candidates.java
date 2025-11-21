package com.seatAllocation.Model;

import org.springframework.data.annotation.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
@AllArgsConstructor
@NoArgsConstructor
public class Candidates {

	
	private Integer registration_number;
	private String candidate_name;
	private String gender;
	private String applied_post;
	private String is_pwd;
}
