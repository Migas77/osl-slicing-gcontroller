package org.etsi.osl.example.gc.api.models.openapi;

import com.fasterxml.jackson.annotation.JsonValue;
import javax.annotation.Generated;
import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Gets or Sets synchonicity
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-02T17:56:34.912065962Z[Europe/Lisbon]", comments = "Generator version: 7.17.0")
public enum Synchonicity {
  
  NOT_SUPPORTED("NOT_SUPPORTED"),
  
  BETWEEN_BS_AND_UE("BETWEEN_BS_AND_UE"),
  
  BETWEEN_BS_AND_UE___UE_AND_UE("BETWEEN_BS_AND_UE_&_UE_AND_UE");

  private final String value;

  Synchonicity(String value) {
    this.value = value;
  }

  @JsonValue
  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static Synchonicity fromValue(String value) {
    for (Synchonicity b : Synchonicity.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}

