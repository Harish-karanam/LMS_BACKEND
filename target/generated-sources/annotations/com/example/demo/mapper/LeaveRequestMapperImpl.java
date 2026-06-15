package com.example.demo.mapper;

import com.example.demo.dto.request.LeaveRequestDto;
import com.example.demo.dto.response.LeaveResponseDto;
import com.example.demo.entity.LeaveRequest;
import com.example.demo.entity.LeaveType;
import com.example.demo.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-14T11:57:21+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.50.v20210914-1429, environment: Java 17.0.1 (Eclipse Adoptium)"
)
@Component
public class LeaveRequestMapperImpl implements LeaveRequestMapper {

    @Override
    public LeaveRequest toEntity(LeaveRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        LeaveRequest leaveRequest = new LeaveRequest();

        leaveRequest.setEndDate( dto.getEndDate() );
        leaveRequest.setReason( dto.getReason() );
        leaveRequest.setStartDate( dto.getStartDate() );

        return leaveRequest;
    }

    @Override
    public LeaveResponseDto toResponseDto(LeaveRequest leaveRequest) {
        if ( leaveRequest == null ) {
            return null;
        }

        LeaveResponseDto leaveResponseDto = new LeaveResponseDto();

        leaveResponseDto.setEmployeeName( leaveRequestUserFirstName( leaveRequest ) );
        leaveResponseDto.setLeaveType( leaveRequestLeaveTypeName( leaveRequest ) );
        leaveResponseDto.setEndDate( leaveRequest.getEndDate() );
        leaveResponseDto.setHrComment( leaveRequest.getHrComment() );
        leaveResponseDto.setId( leaveRequest.getId() );
        leaveResponseDto.setManagerComment( leaveRequest.getManagerComment() );
        leaveResponseDto.setReason( leaveRequest.getReason() );
        leaveResponseDto.setStartDate( leaveRequest.getStartDate() );
        leaveResponseDto.setStatus( leaveRequest.getStatus() );
        leaveResponseDto.setTotalDays( leaveRequest.getTotalDays() );

        return leaveResponseDto;
    }

    private String leaveRequestUserFirstName(LeaveRequest leaveRequest) {
        if ( leaveRequest == null ) {
            return null;
        }
        User user = leaveRequest.getUser();
        if ( user == null ) {
            return null;
        }
        String firstName = user.getFirstName();
        if ( firstName == null ) {
            return null;
        }
        return firstName;
    }

    private String leaveRequestLeaveTypeName(LeaveRequest leaveRequest) {
        if ( leaveRequest == null ) {
            return null;
        }
        LeaveType leaveType = leaveRequest.getLeaveType();
        if ( leaveType == null ) {
            return null;
        }
        String name = leaveType.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }
}
