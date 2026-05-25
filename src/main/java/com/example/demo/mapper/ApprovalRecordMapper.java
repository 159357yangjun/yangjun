package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;//导入mapper（联系数据库和java）
import com.example.demo.entity.ApprovalRecord;
import org.apache.ibatis.annotations.Param;//导入注解
import org.apache.ibatis.annotations.Select;

import java.util.List;
//数据库操作层
public interface ApprovalRecordMapper extends BaseMapper<ApprovalRecord> {

    //根据id找所有的记录
    @Select("SELECT ar.*, u.real_name as approver_name " +
            "FROM approval_record ar " +
            "LEFT JOIN user u ON ar.approver_id = u.id " +
            "WHERE ar.order_id = #{orderId} ORDER BY ar.created_at DESC")
    List<ApprovalRecord> findByOrderId(@Param("orderId") Long orderId);
}
