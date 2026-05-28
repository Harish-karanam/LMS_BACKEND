package com.example.demo.mapper;

import com.example.demo.dto.request.HolidayCalendarRequestDto;
import com.example.demo.dto.response.HolidayCalendarResponseDto;
import com.example.demo.entity.HolidayCalendar;
import com.example.demo.entity.Project;
import com.example.demo.enums.HolidayType;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-28T10:49:11+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.50.v20210914-1429, environment: Java 17.0.1 (Eclipse Adoptium)"
)
@Component
public class HolidayCalendarMapperImpl implements HolidayCalendarMapper {

    @Override
    public HolidayCalendar toEntity(HolidayCalendarRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        HolidayCalendar holidayCalendar = new HolidayCalendar();

        holidayCalendar.setHolidayDate( dto.getHolidayDate() );
        holidayCalendar.setHolidayName( dto.getHolidayName() );
        if ( dto.getType() != null ) {
            holidayCalendar.setType( Enum.valueOf( HolidayType.class, dto.getType() ) );
        }

        return holidayCalendar;
    }

    @Override
    public HolidayCalendarResponseDto toResponseDto(HolidayCalendar holidayCalendar) {
        if ( holidayCalendar == null ) {
            return null;
        }

        HolidayCalendarResponseDto holidayCalendarResponseDto = new HolidayCalendarResponseDto();

        holidayCalendarResponseDto.setProjectId( holidayCalendarProjectId( holidayCalendar ) );
        holidayCalendarResponseDto.setHolidayDate( holidayCalendar.getHolidayDate() );
        holidayCalendarResponseDto.setHolidayName( holidayCalendar.getHolidayName() );
        holidayCalendarResponseDto.setId( holidayCalendar.getId() );
        if ( holidayCalendar.getType() != null ) {
            holidayCalendarResponseDto.setType( holidayCalendar.getType().name() );
        }

        return holidayCalendarResponseDto;
    }

    private Long holidayCalendarProjectId(HolidayCalendar holidayCalendar) {
        if ( holidayCalendar == null ) {
            return null;
        }
        Project project = holidayCalendar.getProject();
        if ( project == null ) {
            return null;
        }
        Long id = project.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
