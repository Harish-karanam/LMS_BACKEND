package com.example.demo.mapper;

import com.example.demo.dto.request.LeaveTypeRequestDto;
import com.example.demo.dto.response.LeaveTypeResponseDto;
import com.example.demo.entity.LeaveType;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-09T10:39:36+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.50.v20210914-1429, environment: Java 17.0.1 (Eclipse Adoptium)"
)
@Component
public class LeaveTypeMapperImpl implements LeaveTypeMapper {

    @Override
    public LeaveType toEntity(LeaveTypeRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        LeaveType leaveType = new LeaveType();

        leaveType.setCarryForward( dto.getCarryForward() );
        leaveType.setMaxDays( dto.getMaxDays() );
        leaveType.setName( dto.getName() );
        leaveType.setRequiresDocument( dto.getRequiresDocument() );

        return leaveType;
    }

    @Override
    public LeaveTypeResponseDto toResponseDto(LeaveType leaveType) {
        if ( leaveType == null ) {
            return null;
        }

        LeaveTypeResponseDto leaveTypeResponseDto = new LeaveTypeResponseDto();

        leaveTypeResponseDto.setCarryForward( leaveType.getCarryForward() );
        leaveTypeResponseDto.setId( leaveType.getId() );
        leaveTypeResponseDto.setMaxDays( leaveType.getMaxDays() );
        leaveTypeResponseDto.setName( leaveType.getName() );
        leaveTypeResponseDto.setRequiresDocument( leaveType.getRequiresDocument() );

        return leaveTypeResponseDto;
    }
}
