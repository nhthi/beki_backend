package ctu.beki.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WordRequest {
    private String original;
    private String meaning;
    private String context;
    private String translatedContext;
}

