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
public class Centers {

	
	private Integer center_id;
	private String center_name;
	private Integer capacity;
	private String is_pwd_friendly;

}
