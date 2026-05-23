package com.hyrule.sheikahregisterr.dto.response;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GeneralResponse<T> {
    private String message;
    private int status;
    private LocalDateTime timestamp;
    private String uri;
    private T data;
}