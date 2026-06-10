package com.example.demo.mapper;

import com.example.demo.dto.request.UserRequestDto;
import com.example.demo.dto.response.UserResponseDto;
import com.example.demo.entity.Department;
import com.example.demo.entity.Project;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-09T12:49:57+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.50.v20210914-1429, environment: Java 17.0.1 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toEntity(UserRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        User user = new User();

        user.setEmail( dto.getEmail() );
        user.setEmployeeCode( dto.getEmployeeCode() );
        user.setFirstName( dto.getFirstName() );
        user.setJoiningDate( dto.getJoiningDate() );
        user.setLastName( dto.getLastName() );
        user.setPassword( dto.getPassword() );

        return user;
    }

    @Override
    public UserResponseDto toResponseDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setRoleName( userRoleRoleName( user ) );
        userResponseDto.setManagerId( userManagerId( user ) );
        userResponseDto.setManagerName( userManagerFirstName( user ) );
        userResponseDto.setDepartmentName( userDepartmentDepartmentName( user ) );
        userResponseDto.setProjectName( userProjectProjectName( user ) );
        userResponseDto.setEmail( user.getEmail() );
        userResponseDto.setEmployeeCode( user.getEmployeeCode() );
        userResponseDto.setFirstName( user.getFirstName() );
        userResponseDto.setId( user.getId() );
        userResponseDto.setJoiningDate( user.getJoiningDate() );
        userResponseDto.setLastName( user.getLastName() );
        userResponseDto.setStatus( user.getStatus() );

        return userResponseDto;
    }

    private String userRoleRoleName(User user) {
        if ( user == null ) {
            return null;
        }
        Role role = user.getRole();
        if ( role == null ) {
            return null;
        }
        String roleName = role.getRoleName();
        if ( roleName == null ) {
            return null;
        }
        return roleName;
    }

    private Long userManagerId(User user) {
        if ( user == null ) {
            return null;
        }
        User manager = user.getManager();
        if ( manager == null ) {
            return null;
        }
        Long id = manager.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String userManagerFirstName(User user) {
        if ( user == null ) {
            return null;
        }
        User manager = user.getManager();
        if ( manager == null ) {
            return null;
        }
        String firstName = manager.getFirstName();
        if ( firstName == null ) {
            return null;
        }
        return firstName;
    }

    private String userDepartmentDepartmentName(User user) {
        if ( user == null ) {
            return null;
        }
        Department department = user.getDepartment();
        if ( department == null ) {
            return null;
        }
        String departmentName = department.getDepartmentName();
        if ( departmentName == null ) {
            return null;
        }
        return departmentName;
    }

    private String userProjectProjectName(User user) {
        if ( user == null ) {
            return null;
        }
        Project project = user.getProject();
        if ( project == null ) {
            return null;
        }
        String projectName = project.getProjectName();
        if ( projectName == null ) {
            return null;
        }
        return projectName;
    }
}
