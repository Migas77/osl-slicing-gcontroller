package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.model.UEResponse;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * ResponseWrapperListUEResponse
 */

@JsonTypeName("ResponseWrapper_list_UEResponse__")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-02T19:30:38.814036421Z[Europe/Lisbon]", comments = "Generator version: 7.17.0")
public class ResponseWrapperListUEResponse {

  private String description;

  @Valid
  private List<@Valid UEResponse> data = new ArrayList<>();

  public ResponseWrapperListUEResponse() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public ResponseWrapperListUEResponse(String description, List<@Valid UEResponse> data) {
    this.description = description;
    this.data = data;
  }

  public ResponseWrapperListUEResponse description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
   */
  @NotNull 
  @Schema(name = "description", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public ResponseWrapperListUEResponse data(List<@Valid UEResponse> data) {
    this.data = data;
    return this;
  }

  public ResponseWrapperListUEResponse addDataItem(UEResponse dataItem) {
    if (this.data == null) {
      this.data = new ArrayList<>();
    }
    this.data.add(dataItem);
    return this;
  }

  /**
   * Get data
   * @return data
   */
  @NotNull @Valid 
  @Schema(name = "data", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("data")
  public List<@Valid UEResponse> getData() {
    return data;
  }

  public void setData(List<@Valid UEResponse> data) {
    this.data = data;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ResponseWrapperListUEResponse responseWrapperListUEResponse = (ResponseWrapperListUEResponse) o;
    return Objects.equals(this.description, responseWrapperListUEResponse.description) &&
        Objects.equals(this.data, responseWrapperListUEResponse.data);
  }

  @Override
  public int hashCode() {
    return Objects.hash(description, data);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ResponseWrapperListUEResponse {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

