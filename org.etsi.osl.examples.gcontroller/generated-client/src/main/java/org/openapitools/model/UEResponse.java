package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Arrays;
import org.openapitools.jackson.nullable.JsonNullable;
import org.openapitools.model.CustomBoolean;
import org.openapitools.model.OperationalState;
import org.springframework.lang.Nullable;
import java.util.NoSuchElementException;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * UEResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-02T19:30:38.814036421Z[Europe/Lisbon]", comments = "Generator version: 7.17.0")
public class UEResponse {

  private Integer id;

  private Integer IMSI;

  private String slice;

  private JsonNullable<OperationalState> operationalState = JsonNullable.<OperationalState>undefined();

  private JsonNullable<Boolean> AMDATA = JsonNullable.<Boolean>undefined();

  private JsonNullable<String> SNSSAI = JsonNullable.<String>undefined();

  private JsonNullable<String> DNN = JsonNullable.<String>undefined();

  private JsonNullable<CustomBoolean> DEFAULT = JsonNullable.<CustomBoolean>undefined();

  private JsonNullable<CustomBoolean> uecanSendSNSSAI = JsonNullable.<CustomBoolean>undefined();

  private JsonNullable<String> imSIGroupNAME = JsonNullable.<String>undefined();

  private JsonNullable<Integer> numIMSIs = JsonNullable.<Integer>undefined();

  public UEResponse() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public UEResponse(Integer id, Integer IMSI, String slice) {
    this.id = id;
    this.IMSI = IMSI;
    this.slice = slice;
  }

  public UEResponse id(Integer id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  @NotNull 
  @Schema(name = "id", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public UEResponse IMSI(Integer IMSI) {
    this.IMSI = IMSI;
    return this;
  }

  /**
   * Get IMSI
   * @return IMSI
   */
  @NotNull 
  @Schema(name = "IMSI", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("IMSI")
  public Integer getIMSI() {
    return IMSI;
  }

  public void setIMSI(Integer IMSI) {
    this.IMSI = IMSI;
  }

  public UEResponse slice(String slice) {
    this.slice = slice;
    return this;
  }

  /**
   * Get slice
   * @return slice
   */
  @NotNull 
  @Schema(name = "slice", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("slice")
  public String getSlice() {
    return slice;
  }

  public void setSlice(String slice) {
    this.slice = slice;
  }

  public UEResponse operationalState(OperationalState operationalState) {
    this.operationalState = JsonNullable.of(operationalState);
    return this;
  }

  /**
   * Get operationalState
   * @return operationalState
   */
  @Valid 
  @Schema(name = "operational_state", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("operational_state")
  public JsonNullable<OperationalState> getOperationalState() {
    return operationalState;
  }

  public void setOperationalState(JsonNullable<OperationalState> operationalState) {
    this.operationalState = operationalState;
  }

  public UEResponse AMDATA(Boolean AMDATA) {
    this.AMDATA = JsonNullable.of(AMDATA);
    return this;
  }

  /**
   * Get AMDATA
   * @return AMDATA
   */
  
  @Schema(name = "AMDATA", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("AMDATA")
  public JsonNullable<Boolean> getAMDATA() {
    return AMDATA;
  }

  public void setAMDATA(JsonNullable<Boolean> AMDATA) {
    this.AMDATA = AMDATA;
  }

  public UEResponse SNSSAI(String SNSSAI) {
    this.SNSSAI = JsonNullable.of(SNSSAI);
    return this;
  }

  /**
   * Get SNSSAI
   * @return SNSSAI
   */
  
  @Schema(name = "SNSSAI", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("SNSSAI")
  public JsonNullable<String> getSNSSAI() {
    return SNSSAI;
  }

  public void setSNSSAI(JsonNullable<String> SNSSAI) {
    this.SNSSAI = SNSSAI;
  }

  public UEResponse DNN(String DNN) {
    this.DNN = JsonNullable.of(DNN);
    return this;
  }

  /**
   * Get DNN
   * @return DNN
   */
  
  @Schema(name = "DNN", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("DNN")
  public JsonNullable<String> getDNN() {
    return DNN;
  }

  public void setDNN(JsonNullable<String> DNN) {
    this.DNN = DNN;
  }

  public UEResponse DEFAULT(CustomBoolean DEFAULT) {
    this.DEFAULT = JsonNullable.of(DEFAULT);
    return this;
  }

  /**
   * Get DEFAULT
   * @return DEFAULT
   */
  @Valid 
  @Schema(name = "DEFAULT", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("DEFAULT")
  public JsonNullable<CustomBoolean> getDEFAULT() {
    return DEFAULT;
  }

  public void setDEFAULT(JsonNullable<CustomBoolean> DEFAULT) {
    this.DEFAULT = DEFAULT;
  }

  public UEResponse uecanSendSNSSAI(CustomBoolean uecanSendSNSSAI) {
    this.uecanSendSNSSAI = JsonNullable.of(uecanSendSNSSAI);
    return this;
  }

  /**
   * Get uecanSendSNSSAI
   * @return uecanSendSNSSAI
   */
  @Valid 
  @Schema(name = "UEcanSendSNSSAI", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("UEcanSendSNSSAI")
  public JsonNullable<CustomBoolean> getUecanSendSNSSAI() {
    return uecanSendSNSSAI;
  }

  public void setUecanSendSNSSAI(JsonNullable<CustomBoolean> uecanSendSNSSAI) {
    this.uecanSendSNSSAI = uecanSendSNSSAI;
  }

  public UEResponse imSIGroupNAME(String imSIGroupNAME) {
    this.imSIGroupNAME = JsonNullable.of(imSIGroupNAME);
    return this;
  }

  /**
   * Get imSIGroupNAME
   * @return imSIGroupNAME
   */
  
  @Schema(name = "IMSIGroupNAME", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("IMSIGroupNAME")
  public JsonNullable<String> getImSIGroupNAME() {
    return imSIGroupNAME;
  }

  public void setImSIGroupNAME(JsonNullable<String> imSIGroupNAME) {
    this.imSIGroupNAME = imSIGroupNAME;
  }

  public UEResponse numIMSIs(Integer numIMSIs) {
    this.numIMSIs = JsonNullable.of(numIMSIs);
    return this;
  }

  /**
   * Get numIMSIs
   * @return numIMSIs
   */
  
  @Schema(name = "numIMSIs", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("numIMSIs")
  public JsonNullable<Integer> getNumIMSIs() {
    return numIMSIs;
  }

  public void setNumIMSIs(JsonNullable<Integer> numIMSIs) {
    this.numIMSIs = numIMSIs;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UEResponse ueResponse = (UEResponse) o;
    return Objects.equals(this.id, ueResponse.id) &&
        Objects.equals(this.IMSI, ueResponse.IMSI) &&
        Objects.equals(this.slice, ueResponse.slice) &&
        equalsNullable(this.operationalState, ueResponse.operationalState) &&
        equalsNullable(this.AMDATA, ueResponse.AMDATA) &&
        equalsNullable(this.SNSSAI, ueResponse.SNSSAI) &&
        equalsNullable(this.DNN, ueResponse.DNN) &&
        equalsNullable(this.DEFAULT, ueResponse.DEFAULT) &&
        equalsNullable(this.uecanSendSNSSAI, ueResponse.uecanSendSNSSAI) &&
        equalsNullable(this.imSIGroupNAME, ueResponse.imSIGroupNAME) &&
        equalsNullable(this.numIMSIs, ueResponse.numIMSIs);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, IMSI, slice, hashCodeNullable(operationalState), hashCodeNullable(AMDATA), hashCodeNullable(SNSSAI), hashCodeNullable(DNN), hashCodeNullable(DEFAULT), hashCodeNullable(uecanSendSNSSAI), hashCodeNullable(imSIGroupNAME), hashCodeNullable(numIMSIs));
  }

  private static <T> int hashCodeNullable(JsonNullable<T> a) {
    if (a == null) {
      return 1;
    }
    return a.isPresent() ? Arrays.deepHashCode(new Object[]{a.get()}) : 31;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UEResponse {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    IMSI: ").append(toIndentedString(IMSI)).append("\n");
    sb.append("    slice: ").append(toIndentedString(slice)).append("\n");
    sb.append("    operationalState: ").append(toIndentedString(operationalState)).append("\n");
    sb.append("    AMDATA: ").append(toIndentedString(AMDATA)).append("\n");
    sb.append("    SNSSAI: ").append(toIndentedString(SNSSAI)).append("\n");
    sb.append("    DNN: ").append(toIndentedString(DNN)).append("\n");
    sb.append("    DEFAULT: ").append(toIndentedString(DEFAULT)).append("\n");
    sb.append("    uecanSendSNSSAI: ").append(toIndentedString(uecanSendSNSSAI)).append("\n");
    sb.append("    imSIGroupNAME: ").append(toIndentedString(imSIGroupNAME)).append("\n");
    sb.append("    numIMSIs: ").append(toIndentedString(numIMSIs)).append("\n");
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

