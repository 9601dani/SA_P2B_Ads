package com.codenbugs.ads.chargeperiod.infraestructure.inputadapters.mapper;

import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;
import com.codenbugs.ads.chargeperiod.infraestructure.inputadapters.dto.ChargePeriodResponseDto;
import org.springframework.stereotype.Component;

@Component
public class ChargePeriodRestMapper {

    public ChargePeriodResponseDto toResponseDto(ChargePeriodDomainEntity domainEntity){

        if(domainEntity == null){
            return  null;
        }

        return ChargePeriodResponseDto.builder()
                .id(domainEntity.getId())
                .targetType(domainEntity.getTargetType())
                .cost(domainEntity.getCost())
                .durationDays(domainEntity.getDurationDays())
                .build();
    }


}
