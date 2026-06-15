package com.example.demo.mapper;

import com.example.demo.dto.request.ProjectRequestDto;
import com.example.demo.dto.response.ProjectResponseDto;
import com.example.demo.entity.Project;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-14T11:57:21+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.50.v20210914-1429, environment: Java 17.0.1 (Eclipse Adoptium)"
)
@Component
public class ProjectMapperImpl implements ProjectMapper {

    @Override
    public Project toEntity(ProjectRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Project project = new Project();

        project.setCalendarType( dto.getCalendarType() );
        project.setProjectName( dto.getProjectName() );
        project.setWeekendConfig( dto.getWeekendConfig() );

        return project;
    }

    @Override
    public ProjectResponseDto toResponseDto(Project project) {
        if ( project == null ) {
            return null;
        }

        ProjectResponseDto projectResponseDto = new ProjectResponseDto();

        projectResponseDto.setCalendarType( project.getCalendarType() );
        projectResponseDto.setId( project.getId() );
        projectResponseDto.setProjectName( project.getProjectName() );
        projectResponseDto.setWeekendConfig( project.getWeekendConfig() );

        return projectResponseDto;
    }
}
