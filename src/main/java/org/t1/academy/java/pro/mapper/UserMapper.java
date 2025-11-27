package org.t1.academy.java.pro.mapper;

import org.mapstruct.*;
import org.t1.academy.java.pro.dto.UserDto;
import org.t1.academy.java.pro.model.User;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {

    User toEntity(UserDto userDto);

    void updateUserFromDto(UserDto dto, @MappingTarget User product);

    UserDto toUserDto(User user);
}
