package br.com.user.service;

import br.com.user.dto.UserDto;
import br.com.user.entity.User;
import br.com.user.errors.UserNotFound;
import br.com.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public UserDto createUser(UserDto userDto){
        var user = modelMapper.map(userDto, User.class);
        var newUser = userRepository.save(user);
        return modelMapper.map(newUser, UserDto.class);
    }

    public Page<UserDto>findAllUsers(Pageable pageable){
        return userRepository.findAll(pageable).map(user->(modelMapper.map(user, UserDto.class)));
    }

    public User  userFindByIdOrElseTrow(UUID id){
        return userRepository.findById(id).orElseThrow(()->new UserNotFound("User not found  with id: " + id));
    }

    public  UserDto userById(UUID id){
        var user = userFindByIdOrElseTrow(id);
        return modelMapper.map(user, UserDto.class);
    }

    public  UserDto updateUser(UUID id,UserDto userDto){
        var user = userFindByIdOrElseTrow(id);
        modelMapper.map(userDto,user);
        var newUser = userRepository.save(user);
        return modelMapper.map(newUser, UserDto.class);
    }

    public void deleteUser(UUID id){
        var user = userFindByIdOrElseTrow(id);
        userRepository.delete(user);
    }
}
