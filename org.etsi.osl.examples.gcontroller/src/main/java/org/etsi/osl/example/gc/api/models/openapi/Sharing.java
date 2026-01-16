package org.etsi.osl.example.gc.api.models.openapi;

import com.fasterxml.jackson.annotation.JsonValue;
import javax.annotation.Generated;
import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Gets or Sets sharing
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-02T17:56:34.912065962Z[Europe/Lisbon]", comments = "Generator version: 7.17.0")
public enum Sharing {
  
  SHARED("shared"),
  
  NON_SHARED("non_shared");

  private final String value;

  Sharing(String value) {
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
  public static Sharing fromValue(String value) {
    for (Sharing b : Sharing.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}

