package org.etsi.osl.example.gc.api.models.openapi;

import com.fasterxml.jackson.annotation.JsonValue;
import javax.annotation.Generated;
import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Gets or Sets DelayTolerance
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-02T17:56:34.912065962Z[Europe/Lisbon]", comments = "Generator version: 7.17.0")
public enum DelayTolerance {
  
  SUPPORTED("SUPPORTED"),
  
  NOT_SUPPORTED("NOT_SUPPORTED");

  private final String value;

  DelayTolerance(String value) {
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
  public static DelayTolerance fromValue(String value) {
    for (DelayTolerance b : DelayTolerance.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}

