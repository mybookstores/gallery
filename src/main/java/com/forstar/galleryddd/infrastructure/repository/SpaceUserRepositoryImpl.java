package com.forstar.galleryddd.infrastructure.repository;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.forstar.galleryddd.domain.space.entity.SpaceUser;
import com.forstar.galleryddd.domain.space.repository.SpaceUserRepository;
import com.forstar.galleryddd.infrastructure.mapper.SpaceUserMapper;
import org.springframework.stereotype.Service;

/**
 * 空间用户仓储实现
 */
@Service
public class SpaceUserRepositoryImpl extends ServiceImpl<SpaceUserMapper, SpaceUser> implements SpaceUserRepository {
}