package com.codenbugs.ads.adblock.application.ports.output;

import java.time.LocalDate;
import java.util.UUID;

public interface FindingBlockRangeDateByCinemaIdOutputPort {
    boolean existRegistersRangeDate(UUID cinemaId, LocalDate startDate, LocalDate endDate);
}
