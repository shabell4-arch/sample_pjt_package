package com.example.pkgstructure.common.config;

import com.example.pkgstructure.modules.user.scheduler.UserCleanupJob;
import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuartzConfig {

    @Bean
    public JobDetail userCleanupJobDetail() {
        return JobBuilder.newJob(UserCleanupJob.class)
                .withIdentity("userCleanupJob")
                .storeDurably()
                .build();
    }

    @Bean
    public Trigger userCleanupJobTrigger() {
        // 매일 자정에 실행하도록 설정
        SimpleScheduleBuilder scheduleBuilder = SimpleScheduleBuilder.simpleSchedule()
                .withIntervalInHours(24)
                .repeatForever();

        return TriggerBuilder.newTrigger()
                .forJob(userCleanupJobDetail())
                .withIdentity("userCleanupTrigger")
                .withSchedule(scheduleBuilder)
                .build();
    }
}
