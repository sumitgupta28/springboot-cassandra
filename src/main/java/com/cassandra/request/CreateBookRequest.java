package com.cassandra.request;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class CreateBookRequest {

    private String title;
    private String description;
    private String author;
    private Integer year;
}
