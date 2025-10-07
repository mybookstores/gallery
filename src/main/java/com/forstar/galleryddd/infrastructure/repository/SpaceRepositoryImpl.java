package com.forstar.galleryddd.infrastructure.repository;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.forstar.galleryddd.domain.space.entity.Space;
import com.forstar.galleryddd.domain.space.repository.SpaceRepository;
import com.forstar.galleryddd.infrastructure.mapper.SpaceMapper;
import org.springframework.stereotype.Service;

/**
 * 空间仓储实现
 */
@Service
public class SpaceRepositoryImpl extends ServiceImpl<SpaceMapper, Space> implements SpaceRepository {
}