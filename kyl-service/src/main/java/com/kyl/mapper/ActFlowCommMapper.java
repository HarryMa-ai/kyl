package com.kyl.mapper;

import com.kyl.entity.AccreditationRecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ActFlowCommMapper {

    List<AccreditationRecord> findApprovalRecords(@Param("businessId") Long businessId, @Param("taskType") Integer taskType);
}
