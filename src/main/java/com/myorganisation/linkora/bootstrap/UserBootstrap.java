package com.myorganisation.linkora.bootstrap;

import com.github.javafaker.Faker;
import com.myorganisation.linkora.dto.request.UserRequestDto;
import com.myorganisation.linkora.enums.Gender;
import com.myorganisation.linkora.service.UserService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class UserBootstrap implements CommandLineRunner {

    private final UserService userService;

    private final Faker faker = new Faker(new Locale("en"));

    private final Random random = new Random();

    private final Logger logger = LoggerFactory.getLogger(UserBootstrap.class);

    @Override
    public void run(String... args) {

//        if(userService.isNoUserPresent()) {
//
//            for (int i = 0; i < 100; i++) {
//
//                UserRequestDto userRequestDto = new UserRequestDto();
//
//                userRequestDto.setFirstName(faker.name().firstName());
//                userRequestDto.setLastName(faker.name().lastName());
//                userRequestDto.setEmail("user" + i + "@example.com");
//                userRequestDto.setPassword("Password@123");
//
//                userRequestDto.setGender(
//                        random.nextBoolean() ? Gender.MALE : Gender.FEMALE
//                );
//
//                userService.registerUser(userRequestDto);
//            }
//
//            logger.info("Successfully registered 100 random users!");
//        }
    }
}
