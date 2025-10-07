package com.forstar.galleryddd.infrastructure.repository;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.forstar.galleryddd.domain.user.entity.User;
import com.forstar.galleryddd.domain.user.repository.UserRepository;
import com.forstar.galleryddd.infrastructure.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
 * 用户仓储实现
 */
@Service
public class UserRepositoryImpl extends ServiceImpl<UserMapper, User> implements UserRepository {
}