package com.seatAllocation.Repository;


import java.util.List;

import org.springframework.stereotype.Repository;

import com.seatAllocation.Model.Allocation;
import com.seatAllocation.Model.Candidates;
import com.seatAllocation.Model.Centers;
import com.seatAllocation.Model.ExamSlots;

@Repository
public interface SeatAllocationRepository {

	Boolean seatAllocation();
	
	List<Candidates> getCandidateList();

	List<Centers> getCenterList();

	List<ExamSlots> getExamSlotsList();
	
	Boolean addAllocationData(List<Allocation> list);
	
	List<Allocation> getAllocationDtl(Integer registration_number);
 
}
