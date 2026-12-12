package com.nitesh.job.model;

import com.nitesh.job.domain.SocialPlatform;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Embeddable
@Builder
public class SocialLink {
    private SocialPlatform platform;
    private String url;
}
