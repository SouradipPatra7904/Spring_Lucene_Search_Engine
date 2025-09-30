package souradippatra.Spring_Lucene_Search_Engine.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentRequest {
    @NotBlank
    private String title;

    @NotBlank
    private String content;

    private String author;
}
