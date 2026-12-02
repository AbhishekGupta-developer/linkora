package com.myorganisation.linkora.cron;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Component
public class NotificationTask {

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

//    @Scheduled(cron = "0 */5 * * * ?")
//    public void callShopifyApi() {
//        // Call API every five minute
//        System.out.println("Hello");
//    }

    // Every 2 seconds
//    @Scheduled(cron = "*/2 * * * * ?")
//    public void method1() {
//        String time = LocalDateTime.now(ZoneId.of("Asia/Kolkata")).format(formatter);
//        System.out.println(time);
//    }
}
