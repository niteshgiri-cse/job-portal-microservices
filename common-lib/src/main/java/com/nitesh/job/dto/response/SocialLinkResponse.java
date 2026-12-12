package com.nitesh.job.dto.response;

import com.nitesh.job.domain.SocialPlatform;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class SocialLinkResponse {
    private SocialPlatform platform;
    private String url;
}
