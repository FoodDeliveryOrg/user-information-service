package com.codewithshaks.userinfo.service;

import com.codewithshaks.userinfo.dto.UserDTO;
import com.codewithshaks.userinfo.entity.User;
import com.codewithshaks.userinfo.mapper.UserMapper;
import com.codewithshaks.userinfo.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {


    private final UserRepo userRepo;
    public List<UserDTO> getAllUsers() {
        List<User> users = userRepo.findAll();
        return users.stream()
                .map(UserMapper.INSTANCE::mapUserToUserDTO)
                .toList();
    }

    public UserDTO createUser(UserDTO userDTO) {
        User userToBeAdded = UserMapper.INSTANCE.mapUserDTOtoUser(userDTO);
        User savedUser = userRepo.save(userToBeAdded);
        return UserMapper.INSTANCE.mapUserToUserDTO(savedUser);
    }

    public ResponseEntity<UserDTO> getUserById(Integer id) {
        Optional<User> user = userRepo.findById(id);
        if(user.isPresent()) {
            return new ResponseEntity<>(UserMapper.INSTANCE.mapUserToUserDTO(user.get()), HttpStatus.OK);
        }else{
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }
    }
}
