package com.seatAllocation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.seatAllocation.Model.Allocation;
import com.seatAllocation.Service.SeatAllocationService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;




@RestController
@RequestMapping("/")
@AllArgsConstructor
@Slf4j
public class SeatAllocationController {
	
	@Autowired
	private final SeatAllocationService seatAllocationService;
	
	
	@PostMapping("allocate")
	public Boolean seatAllocation() {
		return seatAllocationService.seatAllocation();
		}
	
	@GetMapping("allocate/{registration_number}")
	public List<Allocation> getexamCenter(@PathVariable("registration_number") Integer registration_number) {
		log.info("Inside Registraion number");
		return seatAllocationService.getCenterDtl(registration_number);
		}
	

}
