package com.HospitalManagement.org.module3.dto;

import com.HospitalManagement.org.module3.entity.type.BloodGroupType;
import lombok.Data;

@Data
public class BloodGroupStats {
    private final BloodGroupType bloodGroupType;
    private final Long count;
}
