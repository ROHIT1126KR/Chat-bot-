package com.chat_app_backkend.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Massage {

    private String sender;
    private String content;
    private LocalDateTime timestamp;

    public Massage(String sender, String content) {
        this.sender = sender;
        this.content = content;
        this.timestamp=LocalDateTime.now();
    }
}
