package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.entity.WorkOrder;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

public interface WorkOrderMapper extends BaseMapper<WorkOrder> {

    @Select("SELECT wo.*, u1.real_name as creator_name, u2.real_name as assignee_name " +
            "FROM work_order wo " +
            "LEFT JOIN user u1 ON wo.creator_id = u1.id " +
            "LEFT JOIN user u2 ON wo.assignee_id = u2.id " +
            "WHERE wo.id = #{id}")
    WorkOrder findDetailById(@Param("id") Long id);

    IPage<WorkOrder> selectPageWithNames(Page<WorkOrder> page,
                                          @Param("type") String type,
                                          @Param("status") String status,
                                          @Param("creatorId") Long creatorId);

    @Select("SELECT type, COUNT(*) as cnt FROM work_order GROUP BY type")
    List<Map<String, Object>> countByType();

    @Select("SELECT status, COUNT(*) as cnt FROM work_order GROUP BY status")
    List<Map<String, Object>> countByStatus();
}
