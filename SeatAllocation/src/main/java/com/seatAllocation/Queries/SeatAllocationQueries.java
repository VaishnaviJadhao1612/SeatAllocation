package com.seatAllocation.Queries;

public class SeatAllocationQueries {

			
		public static final String getCandidatesList= "select registration_number,candidate_name,gender,applied_post,is_pwd from Candidates";
		
		public static final String getCentersList= "select center_id,center_name,capacity,is_pwd_friendly from Centers";
		
		public static final String getExamSlotsList= "select slot_time,exam_date from exam_slots";
		
		public static final String addAllocationData= "INSERT INTO allocation_dtl(\r\n"
				+ "	registration_number, candidate_name, gender, applied_post, center_id, center_name, slot_time, exam_date)\r\n"
				+ "	VALUES (:registration_number, :candidate_name, :gender, :applied_post, :center_id, :center_name, :exam_time, :exam_date)";

		public static final String getAllocationDataById = "SELECT registration_number, candidate_name, gender, applied_post, center_id, center_name, slot_time as exam_time, exam_date\r\n"
				+ " from allocation_dtl where registration_number=:registration_number ";
	
}
