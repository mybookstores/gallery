package com.forstar.galleryddd.interfaces.assembler;

import com.forstar.galleryddd.domain.space.entity.Space;
import com.forstar.galleryddd.interfaces.dto.space.SpaceAddRequest;
import com.forstar.galleryddd.interfaces.dto.space.SpaceEditRequest;
import com.forstar.galleryddd.interfaces.dto.space.SpaceUpdateRequest;
import org.springframework.beans.BeanUtils;

/**
 * 空间对象转换
 */
public class SpaceAssembler {

    public static Space toSpaceEntity(SpaceAddRequest request) {
        Space space = new Space();
        BeanUtils.copyProperties(request, space);
        return space;
    }

    public static Space toSpaceEntity(SpaceUpdateRequest request) {
        Space space = new Space();
        BeanUtils.copyProperties(request, space);
        return space;
    }

    public static Space toSpaceEntity(SpaceEditRequest request) {
        Space space = new Space();
        BeanUtils.copyProperties(request, space);
        return space;
    }
}