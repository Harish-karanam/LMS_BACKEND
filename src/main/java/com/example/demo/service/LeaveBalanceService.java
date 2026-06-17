package com.example.demo.service;



import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import com.example.demo.dto.response.HrLeaveBalanceDto;
import com.example.demo.dto.response.LeaveBalanceResponseDto;
import com.example.demo.entity.LeaveBalance;
import com.example.demo.entity.User;
import com.example.demo.exception.InvalidRequestException;
import com.example.demo.mapper.LeaveBalanceMapper;

import com.example.demo.repository.LeaveBalanceRepository;

@Service
@RequiredArgsConstructor
public class LeaveBalanceService {

    private final LeaveBalanceRepository leaveBalanceRepository;

    private final LeaveBalanceMapper leaveBalanceMapper;

    public List<LeaveBalanceResponseDto> getAllBalances() {

        return leaveBalanceRepository.findAll()
                .stream()
                .map(leaveBalanceMapper::toResponseDto)
                .toList();
    }
    public List<HrLeaveBalanceDto> getHrLeaveBalances() {

        List<LeaveBalance> balances = leaveBalanceRepository.findAll();

        Map<Long, HrLeaveBalanceDto> map = new LinkedHashMap<>();

        for (LeaveBalance lb : balances) {

            User user = lb.getUser();

            HrLeaveBalanceDto dto = map.computeIfAbsent(
                user.getId(),
                id -> new HrLeaveBalanceDto(
                    user.getEmployeeCode(),
                    user.getFirstName() + " " + user.getLastName(),
                    0.0,
                    0.0,
                    0.0,
                    0.0,
                    0.0
                )
            );

            String leaveType = lb.getLeaveType().getName();

            switch (leaveType) {

                case "SICK_LEAVE":
                    dto.setSickLeave(lb.getRemainingDays());
                    break;

                case "CASUAL_LEAVE":
                    dto.setCasualLeave(lb.getRemainingDays());
                    break;

                case "EARNED_LEAVE":
                    dto.setEarnedLeave(lb.getRemainingDays());
                    break;

                case "MATERNITY_LEAVE":
                    dto.setMaternityLeave(lb.getRemainingDays());
                    break;

                case "LOP":
                    dto.setLop(lb.getRemainingDays());
                    break;
            }
        }

        return new ArrayList<>(map.values());
    }

    public LeaveBalanceResponseDto getBalanceById(Long id) {

        return leaveBalanceRepository.findById(id)
                .map(leaveBalanceMapper::toResponseDto)
                .orElseThrow(() ->
                new InvalidRequestException(
                        "Balnce not found"));
    }
}