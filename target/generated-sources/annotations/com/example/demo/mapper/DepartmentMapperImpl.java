package com.example.demo.mapper;

import com.example.demo.dto.request.DepartmentRequestDto;
import com.example.demo.dto.response.DepartmentResponseDto;
import com.example.demo.entity.Department;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-14T11:57:21+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.50.v20210914-1429, environment: Java 17.0.1 (Eclipse Adoptium)"
)
@Component
public class DepartmentMapperImpl implements DepartmentMapper {

    @Override
    public Department toEntity(DepartmentRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Department department = new Department();

        department.setDepartmentName( dto.getDepartmentName() );

        return department;
    }

    @Override
    public DepartmentResponseDto toResponseDto(Department department) {
        if ( department == null ) {
            return null;
        }

        DepartmentResponseDto departmentResponseDto = new DepartmentResponseDto();

        departmentResponseDto.setDepartmentName( department.getDepartmentName() );
        departmentResponseDto.setId( department.getId() );

        return departmentResponseDto;
    }
}
