package org.etsi.osl.example.gc.api.models.openapi;

import com.fasterxml.jackson.annotation.JsonValue;
import javax.annotation.Generated;
import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Gets or Sets energyKPI
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-02T17:56:34.912065962Z[Europe/Lisbon]", comments = "Generator version: 7.17.0")
public enum EnergyKPI {
  
  E_MBBEE_PERF_REQ("eMBBEEPerfReq"),
  
  U_RLLCEE_PERF_REQ("uRLLCEEPerfReq"),
  
  M_IO_TEE_PERF_REQ("mIoTEEPerfReq");

  private final String value;

  EnergyKPI(String value) {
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
  public static EnergyKPI fromValue(String value) {
    for (EnergyKPI b : EnergyKPI.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}

