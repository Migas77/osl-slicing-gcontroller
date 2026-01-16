package org.etsi.osl.example.gc.api.models.openapi;

import com.fasterxml.jackson.annotation.JsonValue;
import javax.annotation.Generated;
import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Gets or Sets uEmobilityLevel
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-02T17:56:34.912065962Z[Europe/Lisbon]", comments = "Generator version: 7.17.0")
public enum UEmobilityLevel {
  
  STATIONARY("stationary"),
  
  NOMADIC("nomadic"),
  
  RESTRICTED_MOBILITY("restricted_mobility"),
  
  FULLY_MOBILITY("fully_mobility");

  private final String value;

  UEmobilityLevel(String value) {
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
  public static UEmobilityLevel fromValue(String value) {
    for (UEmobilityLevel b : UEmobilityLevel.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}

