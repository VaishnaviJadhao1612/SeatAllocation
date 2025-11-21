package com.seatAllocation.Model;

import java.sql.Date;

import org.springframework.data.annotation.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
@AllArgsConstructor
@NoArgsConstructor
public class Allocation {
	
	private Integer registration_number;
	private String candidate_name;
	private String gender;
	private String applied_post;
	private Integer center_id;
	private String center_name;
	private String exam_time;
	private Date exam_date;
}
