package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import com.example.demo.dto.request.UserRequestDto;
import com.example.demo.dto.response.UserResponseDto;
import com.example.demo.entity.*;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.*;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final DepartmentRepository departmentRepository;

    private final ProjectRepository projectRepository;

    private final LeaveTypeRepository leaveTypeRepository;

    private final LeaveBalanceRepository leaveBalanceRepository;

    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;

    public UserResponseDto createUser(UserRequestDto dto) {

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

//        if (userRepository.existsByEmployeeCode(dto.getEmployeeCode())) {
//            throw new DuplicateResourceException("Employee code already exists");
//        }

        User user = userMapper.toEntity(dto);
        user.setEmployeeCode(generateEmployeeCode());

        Role role = roleRepository.findById(dto.getRoleId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found"));

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found"));

        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found"));

        user.setRole(role);
        user.setDepartment(department);
        user.setProject(project);

        if (dto.getManagerId() != null) {

            User manager = userRepository.findById(dto.getManagerId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Manager not found"));

            user.setManager(manager);
        }

        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        User savedUser = userRepository.save(user);

        createLeaveBalancesForUser(savedUser);

        return userMapper.toResponseDto(savedUser);
    }
    //employee code generation
    private String generateEmployeeCode() {

        User lastUser =
            userRepository.findTopByEmployeeCodeIsNotNullOrderByEmployeeCodeDesc();

        if (lastUser == null) {
            return "EMP001";
        }

        String lastCode = lastUser.getEmployeeCode();

        int number = Integer.parseInt(lastCode.substring(3));

        return String.format("EMP%03d", number + 1);
    }

    private void createLeaveBalancesForUser(User user) {

        Integer currentYear = LocalDate.now().getYear();

        List<LeaveType> leaveTypes = leaveTypeRepository.findAll();

        for (LeaveType leaveType : leaveTypes) {

            LeaveBalance leaveBalance = new LeaveBalance();

            leaveBalance.setUser(user);
            leaveBalance.setLeaveType(leaveType);
            leaveBalance.setYear(currentYear);

            leaveBalance.setTotalDays(leaveType.getMaxDays().doubleValue());
            leaveBalance.setUsedDays(0.0);
            leaveBalance.setRemainingDays(leaveType.getMaxDays().doubleValue());

            leaveBalanceRepository.save(leaveBalance);
        }
    }

    public UserResponseDto getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        return userMapper.toResponseDto(user);
    }

    public List<UserResponseDto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponseDto)
                .toList();
    }

    public void deleteUser(Long id) {

        userRepository.deleteById(id);
    }
}