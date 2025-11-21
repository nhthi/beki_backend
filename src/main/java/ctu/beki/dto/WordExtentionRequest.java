package ctu.beki.dto;

import ctu.beki.models.Word;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WordExtentionRequest {
    private Word word;
    private Long lessonId;
    private String email;
}

