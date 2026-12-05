package com.example.newsapi.common.mapper;

import com.example.newsapi.common.response.UserRespone;
import com.example.newsapi.common.resquest.UserCreationRequest;
import com.example.newsapi.common.resquest.UserUpdateRequest;
import com.example.newsapi.features.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {
    User toUser(UserCreationRequest userCreationRequest);
    UserRespone toUserRespone(User user);
    void updateUser(@MappingTarget User user, UserUpdateRequest userUpdateRequest);
}
