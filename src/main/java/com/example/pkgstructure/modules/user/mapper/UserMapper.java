package com.example.pkgstructure.modules.user.mapper;

import com.example.pkgstructure.modules.user.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Mapper
public interface UserMapper {
    void insert(User user);
    Optional<User> selectById(Long id);
    boolean existsByEmail(String email);
    
    List<User> selectByNameContaining(String name);
    List<User> selectByUseYn(String useYn);
    List<User> selectAll();
    
    void update(User user);
    
    // Soft Delete is treated as Update in Service, but we can have specific method if needed
    // void softDelete(@Param("id") Long id, @Param("useYn") String useYn, @Param("modDate") LocalDateTime modDate);
    
    List<User> selectForCleanup(@Param("cutoffDate") LocalDateTime cutoffDate);
    void hardDelete(Long id);
}
