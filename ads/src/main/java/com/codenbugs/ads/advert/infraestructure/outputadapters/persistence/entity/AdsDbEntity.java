package com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.entity;

import com.codenbugs.ads.advert.domain.enums.AdsStatus;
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

@Entity(name = "ad")
@Table(name = "ad", schema = "ad")
@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor(access = PRIVATE)


public class AdsDbEntity {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID DEFAULT uuid_generate_v4()")
    private UUID id;

    @NonNull
    @Column(name = "advertiser_id", nullable = false)
    private UUID advertiserId;

    @NonNull
    @Column(name = "ad_type", nullable = false, columnDefinition = "ad.ad_type_enum")
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private AdsTargetType adType;

    @NonNull
    @Column(name = "ad_status", nullable = false, columnDefinition = "ad.ad_status_enum")
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private AdsStatus adStatus;

    @NonNull
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "image_url", length = 255)
    private String imageUrl;

    @Column(name = "video_url", length = 255)
    private String videoUrl;

    @NonNull
    @Column(name= "total_cost",nullable = false, precision = 10, scale = 2)
    private BigDecimal totalCost;

    @NonNull
    @Column(name = "start_date", nullable = false)
    private Instant startDate;

    @NonNull
    @Column(name = "end_date", nullable = false)
    private Instant endDate;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;
}