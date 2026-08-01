package com.divine.jouranalApp.dto;

import com.divine.jouranalApp.entity.JournalEntry;
import com.divine.jouranalApp.enums.Sentiment;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JournalDto {

    private String id;
    private String title;
    private String content;
    private LocalDateTime date;
    private Sentiment sentiment;
    public JournalDto(JournalEntry entry) {
        this.id = entry.getId().toHexString();   // Convert ObjectId to String
        this.title = entry.getTitle();
        this.content = entry.getContent();
        this.date = entry.getDate();
        this.sentiment = entry.getSentiment();
    }

}
