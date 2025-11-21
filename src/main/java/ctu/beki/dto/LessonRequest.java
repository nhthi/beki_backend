package ctu.beki.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class LessonRequest {
    private String title;
    private String description;
    private Long folderId;
    private List<WordRequest> words;
    private String sourceLangCode;
    private String targetLangCode;

}
