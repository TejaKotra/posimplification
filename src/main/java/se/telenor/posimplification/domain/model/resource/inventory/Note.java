package se.telenor.posimplification.domain.model.resource.inventory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.ZonedDateTime;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Note {
  @JsonProperty("author")
  private String author;

  @JsonProperty("date")
  private ZonedDateTime date;

  @JsonProperty("text")
  private String text;
}

