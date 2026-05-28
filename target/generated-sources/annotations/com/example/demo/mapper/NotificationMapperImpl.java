package com.example.demo.mapper;

import com.example.demo.dto.response.NotificationResponseDto;
import com.example.demo.entity.Notification;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-28T12:24:39+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.50.v20210914-1429, environment: Java 17.0.1 (Eclipse Adoptium)"
)
@Component
public class NotificationMapperImpl implements NotificationMapper {

    @Override
    public NotificationResponseDto toResponseDto(Notification notification) {
        if ( notification == null ) {
            return null;
        }

        NotificationResponseDto notificationResponseDto = new NotificationResponseDto();

        notificationResponseDto.setCreatedAt( notification.getCreatedAt() );
        notificationResponseDto.setId( notification.getId() );
        notificationResponseDto.setMessage( notification.getMessage() );
        notificationResponseDto.setStatus( notification.getStatus() );
        notificationResponseDto.setType( notification.getType() );

        return notificationResponseDto;
    }
}
