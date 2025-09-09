package org.springnewsapi.dto;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

//@AllArgsConstructor
@Getter
@Setter
public class NewsDTO {
    private Long id;
    private String title;
    private String text;

    private Instant date;

    public NewsDTO(Long id, String title, String text, Instant date) {
        this.id = id;
        this.title = title;
        this.text = text;
        this.date = Instant.now();
    }
}
