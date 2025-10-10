package com.codenbugs.ads.advert.infraestructure.persistence.entity;

import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

import static lombok.AccessLevel.PRIVATE;

@Entity(name = "ad")
@Table(name = "ad", schema = "ad")
@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor(access = PRIVATE)


public class AdsDBEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NonNull
    @Column(name = "advertiser_id", nullable = false)
    private Integer advertiserId;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "ad_type", nullable = false)
    private AdsTargetType adType;

    @NonNull
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "image_url", length = 255)
    private String imageUrl;

    @Column(name = "video_url", length = 255)
    private String videoUrl;

    @NonNull
    @Column(name = "start_date", nullable = false)
    private Instant startDate;

    @NonNull
    @Column(name = "end_date", nullable = false)
    private Instant endDate;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;
}