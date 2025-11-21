package com.seatAllocation.Repository;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.seatAllocation.Model.Allocation;
import com.seatAllocation.Model.Candidates;
import com.seatAllocation.Model.Centers;
import com.seatAllocation.Model.ExamSlots;
import com.seatAllocation.Queries.SeatAllocationQueries;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class SeatAllocationRepositoryImpl implements SeatAllocationRepository {

	@Autowired
	private final NamedParameterJdbcTemplate npjt;

	@Override
	public Boolean seatAllocation() {
		return null;
	}

	@Override
	public List<Candidates> getCandidateList() {
		return npjt.query(SeatAllocationQueries.getCandidatesList,
				new BeanPropertyRowMapper<Candidates>(Candidates.class));
	}

	@Override
	public List<Centers> getCenterList() {
		return npjt.query(SeatAllocationQueries.getCentersList, new BeanPropertyRowMapper<Centers>(Centers.class));
	}

	@Override
	public List<ExamSlots> getExamSlotsList() {
		return npjt.query(SeatAllocationQueries.getExamSlotsList,
				new BeanPropertyRowMapper<ExamSlots>(ExamSlots.class));
	}

	@Override
	public Boolean addAllocationData(List<Allocation> list) {
		MapSqlParameterSource params[] = list.stream()
				.map(x -> new MapSqlParameterSource().addValue("registration_number", x.getRegistration_number())
						.addValue("candidate_name", x.getCandidate_name()).addValue("gender", x.getGender())
						.addValue("applied_post", x.getApplied_post()).addValue("center_id", x.getCenter_id())
						.addValue("center_name", x.getCenter_name()).addValue("exam_date", x.getExam_date())
						.addValue("exam_time", x.getExam_time()))
				.toArray(MapSqlParameterSource[]::new);

		int status[] = npjt.batchUpdate(SeatAllocationQueries.addAllocationData, params);

		if (!Arrays.asList(status).contains(0)) {
			return true;
		}
		return false;
	}

	@Override
	public List<Allocation> getAllocationDtl(Integer registration_number) {
		  MapSqlParameterSource params = new MapSqlParameterSource().addValue("registration_number", registration_number);
	        List<Allocation> result = npjt.query(SeatAllocationQueries.getAllocationDataById, params, new BeanPropertyRowMapper<Allocation>(Allocation.class));
	        return result;
	}

}
