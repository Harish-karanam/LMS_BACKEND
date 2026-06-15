package com.example.demo.mapper;

import com.example.demo.dto.response.LeaveBalanceResponseDto;
import com.example.demo.entity.LeaveBalance;
import com.example.demo.entity.LeaveType;
import com.example.demo.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-14T11:57:20+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.50.v20210914-1429, environment: Java 17.0.1 (Eclipse Adoptium)"
)
@Component
public class LeaveBalanceMapperImpl implements LeaveBalanceMapper {

    @Override
    public LeaveBalanceResponseDto toResponseDto(LeaveBalance leaveBalance) {
        if ( leaveBalance == null ) {
            return null;
        }

        LeaveBalanceResponseDto leaveBalanceResponseDto = new LeaveBalanceResponseDto();

        leaveBalanceResponseDto.setUserId( leaveBalanceUserId( leaveBalance ) );
        leaveBalanceResponseDto.setLeaveTypeId( leaveBalanceLeaveTypeId( leaveBalance ) );
        leaveBalanceResponseDto.setId( leaveBalance.getId() );
        leaveBalanceResponseDto.setRemainingDays( leaveBalance.getRemainingDays() );
        leaveBalanceResponseDto.setTotalDays( leaveBalance.getTotalDays() );
        leaveBalanceResponseDto.setUsedDays( leaveBalance.getUsedDays() );
        leaveBalanceResponseDto.setYear( leaveBalance.getYear() );

        return leaveBalanceResponseDto;
    }

    private Long leaveBalanceUserId(LeaveBalance leaveBalance) {
        if ( leaveBalance == null ) {
            return null;
        }
        User user = leaveBalance.getUser();
        if ( user == null ) {
            return null;
        }
        Long id = user.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long leaveBalanceLeaveTypeId(LeaveBalance leaveBalance) {
        if ( leaveBalance == null ) {
            return null;
        }
        LeaveType leaveType = leaveBalance.getLeaveType();
        if ( leaveType == null ) {
            return null;
        }
        Long id = leaveType.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
