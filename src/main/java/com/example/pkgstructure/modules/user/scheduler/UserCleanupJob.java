package com.example.pkgstructure.modules.user.scheduler;

import com.example.pkgstructure.modules.user.User;
import com.example.pkgstructure.modules.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserCleanupJob implements Job {

    private final UserMapper userMapper;

    @Override
    @Transactional
    public void execute(JobExecutionContext context) throws JobExecutionException {
        log.info("Starting User Cleanup Job");
        
        LocalDateTime cutoffDate = LocalDateTime.now().minusYears(1);
        
        List<User> usersToDelete = userMapper.selectForCleanup(cutoffDate);
        
        if (!usersToDelete.isEmpty()) {
            log.info("Found {} users to delete completely.", usersToDelete.size());
            for (User user : usersToDelete) {
                userMapper.hardDelete(user.getId());
            }
        } else {
            log.info("No users found to delete.");
        }
        
        log.info("Finished User Cleanup Job");
    }
}
