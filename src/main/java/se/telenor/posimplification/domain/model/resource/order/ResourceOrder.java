package se.telenor.posimplification.domain.model.resource.order;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(Include.NON_EMPTY)
public class ResourceOrder {

  @JsonProperty("id")
  private String id;

  @JsonProperty("href")
  private String href;

  @JsonProperty("externalId")
  private String externalId;

  @JsonProperty("state")
  private String state;

  @JsonProperty("description")
  private String description;

  @JsonProperty("priority")
  private Integer priority;

  @JsonProperty("category")
  private String category;

  @JsonProperty("orderDate")
  private ZonedDateTime orderDate;

  @JsonProperty("startDate")
  private ZonedDateTime startDate;

  @JsonProperty("completionDate")
  private ZonedDateTime completionDate;

  @JsonProperty("requestedStartDate")
  private ZonedDateTime requestedStartDate;

  @JsonProperty("requestedCompletionDate")
  private ZonedDateTime requestedCompletionDate;

  @JsonProperty("expectedCompletionDate")
  private ZonedDateTime expectedCompletionDate;

  @JsonProperty("type")
  private String type;

  @JsonProperty("name")
  private String name;

  @Builder.Default
  @JsonProperty("note")
  private List<Note> noteList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("orderRelationship")
  private List<OrderRelationship> orderRelationshipList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("relatedParty")
  private List<RelatedPartyRef> relatedPartyList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("orderItem")
  private List<ResourceOrderItem> orderItemList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("channel")
  private List<RelatedChannel> relatedChannelList = new ArrayList<>();
}
