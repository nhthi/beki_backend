package ctu.beki.models;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "lessons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lesson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "folder_id")
    @JsonIgnore
    private Folder folder;

    // Ngôn ngữ nguồn (ISO 639-1, ví dụ: en)
    @Column(length = 10, nullable = false)
    private String sourceLangCode;

    // Ngôn ngữ đích (ví dụ: vi)
    @Column(length = 10, nullable = false)
    private String targetLangCode;

    @OneToMany(mappedBy = "lesson", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Word> words = new ArrayList<>();
}

