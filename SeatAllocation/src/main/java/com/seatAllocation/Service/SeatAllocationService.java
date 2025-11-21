package com.seatAllocation.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.seatAllocation.Model.Allocation;

import lombok.extern.slf4j.Slf4j;

@Service
public interface SeatAllocationService {

	Boolean seatAllocation();
	
	List<Allocation> getCenterDtl(Integer registration_number);
}
