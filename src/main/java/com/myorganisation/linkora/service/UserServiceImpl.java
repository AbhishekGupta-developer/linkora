package com.myorganisation.linkora.service;

import com.myorganisation.linkora.dto.request.LoginRequestDto;
import com.myorganisation.linkora.dto.request.UserRequestDto;
import com.myorganisation.linkora.dto.response.GenericResponseDto;
import com.myorganisation.linkora.dto.response.LoginResponseDto;
import com.myorganisation.linkora.dto.response.UserResponseDto;
import com.myorganisation.linkora.entity.Account;
import com.myorganisation.linkora.entity.User;
import com.myorganisation.linkora.entity.UserMetaData;
import com.myorganisation.linkora.enums.Gender;
import com.myorganisation.linkora.exception.UserNotFoundException;
import com.myorganisation.linkora.repository.AccountRepository;
import com.myorganisation.linkora.repository.UserMetaDataRepository;
import com.myorganisation.linkora.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
//@Transactional
public class UserServiceImpl implements UserService {

    // DEPENDENCY INJECTION USING AUTOWIRED ANNOTATION => NOT RECOMMENDED
//    @Autowired
//    private UserRepository userRepository;


    // DEPENDENCY INJECTION USING CONSTRUCTOR (PARAMETERISED) INJECTION => RECOMMENDED
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final UserMetaDataRepository userMetaDataRepository;
    private final PasswordEncoder passwordEncoder;

    private final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    public UserServiceImpl(UserRepository userRepository, AccountRepository accountRepository, UserMetaDataRepository userMetaDataRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.userMetaDataRepository = userMetaDataRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        return null;
    }

    @Override
    @Transactional
    public UserResponseDto registerUser(UserRequestDto userRequestDto) {
        User user = mapUserRequestDtoToUser(userRequestDto, new User());

        Account account = new Account();
        account.setUser(user);

        user.setAccount(account);

        userRepository.save(user);

        UserMetaData userMetaData = new UserMetaData();
        userMetaData.setUserId(user.getId());
        userMetaData.setInterest(null);

        userMetaDataRepository.save(userMetaData);


        return mapUserToUserResponseDto(user);
    }

    @Override
    public UserResponseDto getUser(Long id) {
//        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User doesn't exist"));

        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User id: " + id + " doesn't exist!"));

        return mapUserToUserResponseDto(user);
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        List<User> userList = userRepository.findAll();

        if(userList.isEmpty()) {
            logger.info("There is no users in DB!");
        }

        // Native Query
//        List<User> userList = userRepository.getAllUsers();
        List<UserResponseDto> userResponseDtoList = new ArrayList<>();

        for(User user : userList) {
            userResponseDtoList.add(mapUserToUserResponseDto(user));
        }

        return userResponseDtoList;
    }

    @Override
    public UserResponseDto updateUser(Long id, UserRequestDto userRequestDto) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User id: " + id + " doesn't exist!"));

        user = mapUserRequestDtoToUser(userRequestDto, user);

        userRepository.save(user);

        return mapUserToUserResponseDto(user);
    }

    @Override
    public GenericResponseDto removeUser(Long id) {
        User user = userRepository.findById(id).orElse(null);
        GenericResponseDto genericResponseDto = new GenericResponseDto();

        if(user == null) {
            // User doesn't exist in DB
            genericResponseDto.setSuccess(false);
            genericResponseDto.setMessage("User not found");
        } else {
            userRepository.deleteById(id);
            genericResponseDto.setSuccess(true);
            genericResponseDto.setMessage("User name: " + user.getFirstName() + " " + user.getLastName() + " has been removed");
        }

        return genericResponseDto;
    }

    @Override
    public UserResponseDto searchUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElse(null);

        // JPQL
        // User user = userRepository.searchByEmail(email).orElse(null);
        return (user != null) ? mapUserToUserResponseDto(user) : null;
    }

    @Override
    public List<UserResponseDto> searchUsersByFirstName(String firstName) {
        List<User> userList = userRepository.findByFirstName(firstName);
        List<UserResponseDto> userResponseDtoList = new ArrayList<>();

        for(User user : userList) {
            userResponseDtoList.add(mapUserToUserResponseDto(user));
        }

        return userResponseDtoList;
    }

    @Override
    public List<UserResponseDto> searchUsersWithFilter(String name, Gender gender) {
//        List<User> userList = userRepository.findByGenderAndFirstNameContainingOrLastNameContaining(gender, name, name);

        List<User> userList = userRepository.searchByFirstNameAndLastNameWithGender(name, name, gender);
        List<UserResponseDto> userResponseDtoList = new ArrayList<>();

        for(User user : userList) {
            userResponseDtoList.add(mapUserToUserResponseDto(user));
        }

        return userResponseDtoList;
    }

    @Override
    public Page<User> getUserPage(int pageIndex, int pageSize, String sortBy, String sortOrder) {
        Sort sort = sortOrder.equalsIgnoreCase("ASC") ? Sort.by(Sort.Direction.ASC, sortBy) : Sort.by(Sort.Direction.DESC, sortBy);
        Pageable pageable = PageRequest.of(pageIndex, pageSize, sort);

        return userRepository.findAll(pageable);
    }

    @Override
    public Page<UserResponseDto> getUserResponsePage(int pageIndex, int pageSize, String sortBy, String sortOrder) {
        Sort sort = sortOrder.equalsIgnoreCase("ASC") ? Sort.by(Sort.Direction.ASC, sortBy) : Sort.by(Sort.Direction.DESC, sortBy);
        Pageable pageable = PageRequest.of(pageIndex, pageSize, sort);

        return userRepository.findAll(pageable).map(this::mapUserToUserResponseDto);

//        return userRepository.findAll(pageable).map(user -> mapUserToUserResponseDto(user));
    }

    @Override
    public Boolean isNoUserPresent() {
        return userRepository.count() == 0;
    }

    // helper methods

    // map User to UserResponseDto
    private UserResponseDto mapUserToUserResponseDto(User user) {
        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setId(user.getId());
        userResponseDto.setFirstName(user.getFirstName());
        userResponseDto.setLastName(user.getLastName());
        userResponseDto.setGender(user.getGender());
        userResponseDto.setEmail(user.getEmail());
        userResponseDto.setAccount(user.getAccount());

        return userResponseDto;
    }

    // map UserRequestDto to User
    private User mapUserRequestDtoToUser(UserRequestDto userRequestDto, User user) {
        user.setFirstName(userRequestDto.getFirstName());
        user.setLastName(userRequestDto.getLastName());
        user.setUsername(userRequestDto.getUsername());
        user.setGender(userRequestDto.getGender());
        user.setRole(userRequestDto.getRole());
        user.setEmail(userRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));

        return user;
    }
}
