package com.carol22.demo.dto;

import com.carol22.demo.model.TemperatureLog;

import lombok.Data;

@Data
public class TemperatureRecordDto {
      private Double temperature;
    private TemperatureLog.LogType type;
}
