package com.codenbugs.ads.chargeperiod.infraestructure.persistence.entity;

import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

import static lombok.AccessLevel.PRIVATE;


@Entity(name = "charge_period_ad")
@Table(name = "charge_period_ad", schema = "ad")
@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor(access = PRIVATE)
public class ChargePeriodAdDBEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "ad_type", nullable = false)
    private AdsTargetType adType;

    @NonNull
    @Column(name = "duration_days", nullable = false)
    private Integer durationDays;

    @NonNull
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal cost;
}
