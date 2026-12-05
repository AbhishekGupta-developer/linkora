package com.myorganisation.linkora.cron;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;

@Component
public class CronJob {

    private final Logger logger = LoggerFactory.getLogger(CronJob.class);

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

    // Every day at 3AM except on Sundays
    @Scheduled(cron = "0 0 3 * * MON-SAT")
    private void backupDB() {
        // process to actually backup the db
        logger.info("DB Backup completed!");
    }
}
