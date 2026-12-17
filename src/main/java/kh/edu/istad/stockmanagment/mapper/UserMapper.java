package kh.edu.istad.stockmanagment.mapper;

import kh.edu.istad.stockmanagment.dto.UserCreateRequest;
import kh.edu.istad.stockmanagment.dto.UserResponse;
import kh.edu.istad.stockmanagment.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    // What is source?
    // What is target?
    UserResponse mapUserToUserResponse(User user);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

}
