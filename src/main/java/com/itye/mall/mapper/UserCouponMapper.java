package com.itye.mall.mapper;

import com.itye.mall.common.mybatis.BaseMapper;
import com.itye.mall.entity.UserCoupon;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserCouponMapper extends BaseMapper<UserCoupon> {
    List<UserCoupon> selectByUserId(@Param("userId") Long userId, @Param("status") Integer status);

    long countByUserIdAndCouponId(@Param("userId") Long userId, @Param("couponId") Long couponId);
}
