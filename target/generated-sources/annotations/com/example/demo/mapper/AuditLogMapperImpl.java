package com.example.demo.mapper;

import com.example.demo.dto.response.AuditLogResponseDto;
import com.example.demo.entity.AuditLog;
import com.example.demo.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-09T10:39:36+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.50.v20210914-1429, environment: Java 17.0.1 (Eclipse Adoptium)"
)
@Component
public class AuditLogMapperImpl implements AuditLogMapper {

    @Override
    public AuditLogResponseDto toResponseDto(AuditLog auditLog) {
        if ( auditLog == null ) {
            return null;
        }

        AuditLogResponseDto auditLogResponseDto = new AuditLogResponseDto();

        auditLogResponseDto.setPerformedBy( auditLogPerformedById( auditLog ) );
        auditLogResponseDto.setAction( auditLog.getAction() );
        auditLogResponseDto.setCreatedAt( auditLog.getCreatedAt() );
        auditLogResponseDto.setEntityId( auditLog.getEntityId() );
        auditLogResponseDto.setEntityName( auditLog.getEntityName() );
        auditLogResponseDto.setId( auditLog.getId() );

        return auditLogResponseDto;
    }

    private Long auditLogPerformedById(AuditLog auditLog) {
        if ( auditLog == null ) {
            return null;
        }
        User performedBy = auditLog.getPerformedBy();
        if ( performedBy == null ) {
            return null;
        }
        Long id = performedBy.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
