package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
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
 * ResponseWrapperUEResponse
 */

@JsonTypeName("ResponseWrapper_UEResponse_")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-02T19:30:38.814036421Z[Europe/Lisbon]", comments = "Generator version: 7.17.0")
public class ResponseWrapperUEResponse {

  private String description;

  private UEResponse data;

  public ResponseWrapperUEResponse() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public ResponseWrapperUEResponse(String description, UEResponse data) {
    this.description = description;
    this.data = data;
  }

  public ResponseWrapperUEResponse description(String description) {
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

  public ResponseWrapperUEResponse data(UEResponse data) {
    this.data = data;
    return this;
  }

  /**
   * Get data
   * @return data
   */
  @NotNull @Valid 
  @Schema(name = "data", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("data")
  public UEResponse getData() {
    return data;
  }

  public void setData(UEResponse data) {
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
    ResponseWrapperUEResponse responseWrapperUEResponse = (ResponseWrapperUEResponse) o;
    return Objects.equals(this.description, responseWrapperUEResponse.description) &&
        Objects.equals(this.data, responseWrapperUEResponse.data);
  }

  @Override
  public int hashCode() {
    return Objects.hash(description, data);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ResponseWrapperUEResponse {\n");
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

