package com.seatAllocation.Service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.seatAllocation.Model.Allocation;
import com.seatAllocation.Model.Candidates;
import com.seatAllocation.Model.Centers;
import com.seatAllocation.Model.ExamSlots;
import com.seatAllocation.Repository.SeatAllocationRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@AllArgsConstructor
@Service
public class SeatAllocationServiceImpl implements SeatAllocationService{
	
	@Autowired
	private SeatAllocationRepository seatAllocationRepo;
	
	
	@Override
	public Boolean seatAllocation() {
		List<Allocation> finalSeatAllocationList = Collections.emptyList();
		
		List<Candidates> candidatesList =  seatAllocationRepo.getCandidateList();
		log.info("List of Candidates :{}",candidatesList);
		
		List<Centers> centersList = seatAllocationRepo.getCenterList();
		log.info("List of Centers :{}",centersList);
		
		List<ExamSlots> examSlotsList = seatAllocationRepo.getExamSlotsList();
		log.info("List of Exam Slots :{}",examSlotsList);
		
		List<Candidates> femalesList = candidatesList.stream().filter(x->x.getGender().equalsIgnoreCase("F")).collect(Collectors.toList());
		log.info("List of Females:{}",femalesList);
		
		List<Candidates> pwdCandidates = candidatesList.stream().filter(x->x.getIs_pwd().equalsIgnoreCase("Yes")).collect(Collectors.toList());
		log.info("pwd Candidates :{}",pwdCandidates);
		
		List<Candidates> NonPwdMaleCandidates = candidatesList.stream().filter(x->x.getGender().equalsIgnoreCase("M") && x.getIs_pwd().equalsIgnoreCase("No")).collect(Collectors.toList());
		log.info("Non PWD Male Cndidates:{}",NonPwdMaleCandidates);
		
			List<Centers> PwdCenters = centersList.stream().filter(x->x.getIs_pwd_friendly().equalsIgnoreCase("Yes")).collect(Collectors.toList());
			log.info("non Pwd Cnters List:{}",PwdCenters);
			
			Random random = new Random();
			
			List<Allocation> pwdCandidateAllocation =  pwdCandidates.stream().map(x-> {
				Allocation all = new Allocation();
				all.setRegistration_number(x.getRegistration_number());
				all.setCandidate_name(x.getCandidate_name());
				all.setGender(x.getGender());
				all.setApplied_post(x.getApplied_post());
				
				
				Centers randomCenter = PwdCenters.get(random.nextInt(PwdCenters.size()));
				all.setCenter_id(randomCenter.getCenter_id());
				all.setCenter_name(randomCenter.getCenter_name());
			
				ExamSlots slots = examSlotsList.get(random.nextInt(examSlotsList.size()));
				all.setExam_time(slots.getSlot_time());
				all.setExam_date(slots.getExam_date());
				return all;
			}).collect(Collectors.toList());
			 
			List<ExamSlots> femaleExamSlots = examSlotsList.stream().filter(x->!x.getSlot_time().equalsIgnoreCase("16:00-17:30")).collect(Collectors.toList());
			 
			List<Allocation> femaleAllocation = femalesList.stream().map(x-> {
					Allocation all = new Allocation();
					all.setRegistration_number(x.getRegistration_number());
					all.setCandidate_name(x.getCandidate_name());
					all.setGender(x.getGender());
					all.setApplied_post(x.getApplied_post());
					
					
					Centers randomCenter = centersList.get(random.nextInt(centersList.size()));
					all.setCenter_id(randomCenter.getCenter_id());
					all.setCenter_name(randomCenter.getCenter_name());
				
					ExamSlots slots = femaleExamSlots.get(random.nextInt(femaleExamSlots.size()));
					all.setExam_time(slots.getSlot_time());
					all.setExam_date(slots.getExam_date());
					
					return all;
				}).collect(Collectors.toList());
			 
		//	Map<Integer,List<Candidates>> groupedList =  
		//			NonPwdMaleCandidates.stream().collect(Collectors.groupingBy(Candidates::getRegistration_number));
			
			
			
			
			
			List<Allocation> nonPwdCandidateAllocationList = 
					NonPwdMaleCandidates.stream()

					 .collect(Collectors.groupingBy(Candidates::getRegistration_number)) // Map<Integer, List<Candidates>>
				        .entrySet().stream()                            // Stream<Map.Entry<Integer, List<Candidates>>>
				        .filter(entry -> entry.getValue().size() == 1) // only registration numbers with exactly one candidate
				        .map(entry -> entry.getValue().get(0)) 
				.map(x-> {
				Allocation all = new Allocation();
				all.setRegistration_number(x.getRegistration_number());
				all.setCandidate_name(x.getCandidate_name());
				all.setGender(x.getGender());
				all.setApplied_post(x.getApplied_post());
				
				
				Centers randomCenter = centersList.get(random.nextInt(centersList.size()));
				all.setCenter_id(randomCenter.getCenter_id());
				all.setCenter_name(randomCenter.getCenter_name());
			
				ExamSlots slots = examSlotsList.get(random.nextInt(examSlotsList.size()));
				all.setExam_time(slots.getSlot_time());
				all.setExam_date(slots.getExam_date());
				return all;
			}).collect(Collectors.toList());
			 
			
//			//For Duplicate Registrations
//			Map<Integer,List<Allocation>> duplicateRegistationNumbersList = nonPwdCandidateAllocationList.stream().collect(Collectors.groupingBy(Allocation::getRegistration_number));
//			
//			
//			//Random randoms = new Random();
//
//			duplicateRegistationNumbersList.forEach((regNo, list) -> {
//
//			    // Pick one random center
//			    Centers center = centersList.get(random.nextInt(centersList.size()));
//
//			    // Pick one random exam date
//			    ExamSlots selectedDateSlot = examSlotsList.get(random.nextInt(examSlotsList.size()));
//			    Date examDate = selectedDateSlot.getExam_date();
//
//			    // Assign same center & date to all
//			    list.forEach(a -> {
//			        a.setCenter_id(center.getCenter_id());
//			        a.setCenter_name(center.getCenter_name());
//			        a.setExam_date(examDate);
//			    });
//
//			    // Assign different time slots (simply iterate)
//			    for (int i = 0; i < list.size(); i++) {
//			        ExamSlots slot = examSlotsList.get(i % examSlotsList.size());
//			        list.get(i).setExam_time(slot.getSlot_time());
//			    }
//			});

			
			List<Allocation> duplicateNonPwdList = 
				    NonPwdMaleCandidates.stream()

				        // Group by registration number → Map<Integer, List<Candidates>>
				        .collect(Collectors.groupingBy(Candidates::getRegistration_number))
				        .entrySet().stream()

				        // Only those who have more than one application
				        .filter(entry -> entry.getValue().size() > 1)

				        // Process each registration number group
				        .flatMap(entry -> {

				            List<Candidates> candidateList = entry.getValue();
				            List<Allocation> allocations = new ArrayList<>();

				            // Pick one random center for this regNo
				            Centers randomCenter = centersList.get(random.nextInt(centersList.size()));

				            // Pick one random exam date
				            ExamSlots dateSlot = examSlotsList.get(random.nextInt(examSlotsList.size()));
				            Date examDate = dateSlot.getExam_date();

				            // Assign same center + date, different exam time
				            for (int i = 0; i < candidateList.size(); i++) {

				                Candidates c = candidateList.get(i);

				                Allocation all = new Allocation();
				                all.setRegistration_number(c.getRegistration_number());
				                all.setCandidate_name(c.getCandidate_name());
				                all.setGender(c.getGender());
				                all.setApplied_post(c.getApplied_post());

				                // Same for all duplicates
				                all.setCenter_id(randomCenter.getCenter_id());
				                all.setCenter_name(randomCenter.getCenter_name());
				                all.setExam_date(examDate);

				                // Different time slot (cycled)
				                ExamSlots timeSlot = examSlotsList.get(i % examSlotsList.size());
				                all.setExam_time(timeSlot.getSlot_time());

				                allocations.add(all);
				            }

				            return allocations.stream();
				        })
				        .collect(Collectors.toList());

			
			
			
			
			finalSeatAllocationList = Stream.of(pwdCandidateAllocation,femaleAllocation,
			        nonPwdCandidateAllocationList,duplicateNonPwdList)
			    .flatMap(List::stream)
			    .collect(Collectors.toList());

			       

			 
		log.info("Final Allocation List :{}",finalSeatAllocationList);
		
		return seatAllocationRepo.addAllocationData(finalSeatAllocationList);
	}


	@Override
	public List<Allocation> getCenterDtl(Integer registration_number) {
		return seatAllocationRepo.getAllocationDtl(registration_number);
	}
	
	
	
	

}
