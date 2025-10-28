package com.codenbugs.ads.adblock.infrastructure.inputadapter.mapper;

import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;
import com.codenbugs.ads.adblock.infrastructure.inputadapter.dto.AdBlockResponseDto;
import org.springframework.stereotype.Component;

@Component
public class AdBlockRestMapper {

    public AdBlockResponseDto toResponse(AdBlockDomainEntity domainEntity) {
        if (domainEntity == null) {
            return  null;
        }

        return AdBlockResponseDto.builder()
                .id(domainEntity.getId())
                .cinemaId(domainEntity.getCinemaId())
                .adStatus(domainEntity.getAdStatus().name())
                .durationDays(domainEntity.getDurationDays())
                .startDate(domainEntity.getStartDate().toString())
                .endDate(domainEntity.getEndDate().toString())
                .pricePaid(domainEntity.getPricePaid().toString())
                .build();
    }
}
