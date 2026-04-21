package com.app.demo.services;

import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.demo.dtos.LoginUserDto;
import com.app.demo.dtos.RegisterUserDto;
import com.app.demo.dtos.UserDto;
import com.app.demo.exceptions.UserNotFoundException;
import com.app.demo.models.User;
import com.app.demo.repositories.UserRepoistory;

@Service
public class CustomerDetailsService implements UserDetailsService {
    private final UserRepoistory userRepoistory;
    private final ModelMapper modelMapper;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;

    CustomerDetailsService(UserRepoistory userRepoistory, ModelMapper modelMapper, BCryptPasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepoistory = userRepoistory;
        this.modelMapper = modelMapper;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    private User findUserByEmailOrNull(String email) {
        return userRepoistory.findUserByEmail(email).orElse(null);
    }

    private UserDto mapUserToDto(User user) {
        return modelMapper.map(user, UserDto.class);
    }

    private User mapRegisterUserDtoToUser(RegisterUserDto userDto) {
        return modelMapper.map(userDto, User.class);
    }

    public UserDto registerUser(RegisterUserDto userDto) {
        User user = mapRegisterUserDtoToUser(userDto);
        if (findUserByEmailOrNull(user.getEmail()) != null) {
            throw new IllegalArgumentException("Email already in use");
        }
        User savedUser = userRepoistory.save(user);
        return mapUserToDto(savedUser);
    }

    public String authenticateUser(LoginUserDto loginUserDto) {
        User user = findUserByEmailOrNull(loginUserDto.getEmai());
        if( user == null) {
            throw new UserNotFoundException("User not found");
        }
        if(passwordEncoder.matches(user.getPassword(), loginUserDto.getPassword()) == false) {
            throw new BadCredentialsException("Invalid credentials");
        }
        return jwtService.generateToken(user);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepoistory.findUserByEmail(email).orElseThrow(
            () -> new UserNotFoundException("User not found")
        );
    }
    
}
