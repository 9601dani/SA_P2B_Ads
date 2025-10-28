package com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.entity;

import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static lombok.AccessLevel.PRIVATE;


@Entity(name = "charge_period_ad")
@Table(name = "charge_period_ad", schema = "ad")
@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor(access = PRIVATE)
public class ChargePeriodAdDbEntity {
    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID DEFAULT uuid_generate_v4()")
    private UUID id;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "ad_type", nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private AdsTargetType adType;

    @NonNull
    @Column(name = "duration_days", nullable = false)
    private Integer durationDays;

    @NonNull
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal cost;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;
}
