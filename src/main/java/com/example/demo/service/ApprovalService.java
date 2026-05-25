package com.example.demo.service;

//导入plus 的 ServiceImpl 类
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.entity.ApprovalRecord;
import com.example.demo.mapper.ApprovalRecordMapper;//数据库操作工具
import org.springframework.stereotype.Service;//注解

import java.util.List;
//方法封装
@Service
public class ApprovalService extends ServiceImpl<ApprovalRecordMapper, ApprovalRecord> {

    //保存审批记录
    public ApprovalRecord createRecord(ApprovalRecord record) {
        save(record);//继承ServiceImpl 类，调用 save 方法保存数据
        return record;
    }

    //根据工单ID查询审批记录
    public List<ApprovalRecord> findByOrderId(Long orderId) {
        return baseMapper.findByOrderId(orderId);//继承ServiceImpl 类，调用自定义查询方法
    }
}
