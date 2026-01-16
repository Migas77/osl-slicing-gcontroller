package org.etsi.osl.example.gc.api.models.openapi;

import com.fasterxml.jackson.annotation.JsonValue;
import javax.annotation.Generated;
import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Gets or Sets positioning
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-02T17:56:34.912065962Z[Europe/Lisbon]", comments = "Generator version: 7.17.0")
public enum Positioning {
  
  CIDE_CID("CIDE_CID"),
  
  OTDOA("OTDOA"),
  
  RF_FINGERPRINT("RF_fingerprint"),
  
  AECID("AECID"),
  
  HYBRID_POSITIONING("Hybrid_positioning"),
  
  NET_RTK("NET_RTK");

  private final String value;

  Positioning(String value) {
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
  public static Positioning fromValue(String value) {
    for (Positioning b : Positioning.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}

