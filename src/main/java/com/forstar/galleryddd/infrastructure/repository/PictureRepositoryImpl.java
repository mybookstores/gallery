package com.forstar.galleryddd.infrastructure.repository;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.forstar.galleryddd.domain.picture.entity.Picture;
import com.forstar.galleryddd.domain.picture.repository.PictureRepository;
import com.forstar.galleryddd.infrastructure.mapper.PictureMapper;
import org.springframework.stereotype.Service;

/**
 * 图片仓储实现
 */
@Service
public class PictureRepositoryImpl extends ServiceImpl<PictureMapper, Picture> implements PictureRepository {
}