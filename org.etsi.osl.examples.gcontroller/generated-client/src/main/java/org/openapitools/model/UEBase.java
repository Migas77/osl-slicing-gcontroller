package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Arrays;
import org.openapitools.jackson.nullable.JsonNullable;
import org.openapitools.model.CNThptUnit;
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
 * UEBase
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-02T19:30:38.814036421Z[Europe/Lisbon]", comments = "Generator version: 7.17.0")
public class UEBase {

  private JsonNullable<OperationalState> operationalState = JsonNullable.<OperationalState>undefined();

  private Integer IMSI;

  private JsonNullable<Integer> numIMSIs = JsonNullable.<Integer>undefined();

  private String slice;

  private JsonNullable<String> IPV4 = JsonNullable.<String>undefined();

  private JsonNullable<String> IPV6 = JsonNullable.<String>undefined();

  private JsonNullable<Boolean> AMDATA = JsonNullable.<Boolean>undefined();

  private JsonNullable<CustomBoolean> DEFAULT = JsonNullable.<CustomBoolean>undefined();

  private JsonNullable<CustomBoolean> uecanSendSNSSAI = JsonNullable.<CustomBoolean>undefined();

  private JsonNullable<Integer> AMBRUP = JsonNullable.<Integer>undefined();

  private JsonNullable<Integer> AMBRDW = JsonNullable.<Integer>undefined();

  private JsonNullable<Integer> ipV4count = JsonNullable.<Integer>undefined();

  private JsonNullable<CNThptUnit> upUnit = JsonNullable.<CNThptUnit>undefined();

  private JsonNullable<CNThptUnit> dwUnit = JsonNullable.<CNThptUnit>undefined();

  private JsonNullable<String> SNSSAI = JsonNullable.<String>undefined();

  private JsonNullable<String> DNN = JsonNullable.<String>undefined();

  private JsonNullable<String> imSIGroupNAME = JsonNullable.<String>undefined();

  public UEBase() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public UEBase(Integer IMSI, String slice) {
    this.IMSI = IMSI;
    this.slice = slice;
  }

  public UEBase operationalState(OperationalState operationalState) {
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

  public UEBase IMSI(Integer IMSI) {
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

  public UEBase numIMSIs(Integer numIMSIs) {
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

  public UEBase slice(String slice) {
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

  public UEBase IPV4(String IPV4) {
    this.IPV4 = JsonNullable.of(IPV4);
    return this;
  }

  /**
   * Get IPV4
   * @return IPV4
   */
  
  @Schema(name = "IPV4", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("IPV4")
  public JsonNullable<String> getIPV4() {
    return IPV4;
  }

  public void setIPV4(JsonNullable<String> IPV4) {
    this.IPV4 = IPV4;
  }

  public UEBase IPV6(String IPV6) {
    this.IPV6 = JsonNullable.of(IPV6);
    return this;
  }

  /**
   * Get IPV6
   * @return IPV6
   */
  
  @Schema(name = "IPV6", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("IPV6")
  public JsonNullable<String> getIPV6() {
    return IPV6;
  }

  public void setIPV6(JsonNullable<String> IPV6) {
    this.IPV6 = IPV6;
  }

  public UEBase AMDATA(Boolean AMDATA) {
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

  public UEBase DEFAULT(CustomBoolean DEFAULT) {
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

  public UEBase uecanSendSNSSAI(CustomBoolean uecanSendSNSSAI) {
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

  public UEBase AMBRUP(Integer AMBRUP) {
    this.AMBRUP = JsonNullable.of(AMBRUP);
    return this;
  }

  /**
   * Get AMBRUP
   * @return AMBRUP
   */
  
  @Schema(name = "AMBRUP", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("AMBRUP")
  public JsonNullable<Integer> getAMBRUP() {
    return AMBRUP;
  }

  public void setAMBRUP(JsonNullable<Integer> AMBRUP) {
    this.AMBRUP = AMBRUP;
  }

  public UEBase AMBRDW(Integer AMBRDW) {
    this.AMBRDW = JsonNullable.of(AMBRDW);
    return this;
  }

  /**
   * Get AMBRDW
   * @return AMBRDW
   */
  
  @Schema(name = "AMBRDW", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("AMBRDW")
  public JsonNullable<Integer> getAMBRDW() {
    return AMBRDW;
  }

  public void setAMBRDW(JsonNullable<Integer> AMBRDW) {
    this.AMBRDW = AMBRDW;
  }

  public UEBase ipV4count(Integer ipV4count) {
    this.ipV4count = JsonNullable.of(ipV4count);
    return this;
  }

  /**
   * Get ipV4count
   * @return ipV4count
   */
  
  @Schema(name = "IPV4count", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("IPV4count")
  public JsonNullable<Integer> getIpV4count() {
    return ipV4count;
  }

  public void setIpV4count(JsonNullable<Integer> ipV4count) {
    this.ipV4count = ipV4count;
  }

  public UEBase upUnit(CNThptUnit upUnit) {
    this.upUnit = JsonNullable.of(upUnit);
    return this;
  }

  /**
   * Get upUnit
   * @return upUnit
   */
  @Valid 
  @Schema(name = "UPUnit", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("UPUnit")
  public JsonNullable<CNThptUnit> getUpUnit() {
    return upUnit;
  }

  public void setUpUnit(JsonNullable<CNThptUnit> upUnit) {
    this.upUnit = upUnit;
  }

  public UEBase dwUnit(CNThptUnit dwUnit) {
    this.dwUnit = JsonNullable.of(dwUnit);
    return this;
  }

  /**
   * Get dwUnit
   * @return dwUnit
   */
  @Valid 
  @Schema(name = "DWUnit", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("DWUnit")
  public JsonNullable<CNThptUnit> getDwUnit() {
    return dwUnit;
  }

  public void setDwUnit(JsonNullable<CNThptUnit> dwUnit) {
    this.dwUnit = dwUnit;
  }

  public UEBase SNSSAI(String SNSSAI) {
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

  public UEBase DNN(String DNN) {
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

  public UEBase imSIGroupNAME(String imSIGroupNAME) {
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

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UEBase ueBase = (UEBase) o;
    return equalsNullable(this.operationalState, ueBase.operationalState) &&
        Objects.equals(this.IMSI, ueBase.IMSI) &&
        equalsNullable(this.numIMSIs, ueBase.numIMSIs) &&
        Objects.equals(this.slice, ueBase.slice) &&
        equalsNullable(this.IPV4, ueBase.IPV4) &&
        equalsNullable(this.IPV6, ueBase.IPV6) &&
        equalsNullable(this.AMDATA, ueBase.AMDATA) &&
        equalsNullable(this.DEFAULT, ueBase.DEFAULT) &&
        equalsNullable(this.uecanSendSNSSAI, ueBase.uecanSendSNSSAI) &&
        equalsNullable(this.AMBRUP, ueBase.AMBRUP) &&
        equalsNullable(this.AMBRDW, ueBase.AMBRDW) &&
        equalsNullable(this.ipV4count, ueBase.ipV4count) &&
        equalsNullable(this.upUnit, ueBase.upUnit) &&
        equalsNullable(this.dwUnit, ueBase.dwUnit) &&
        equalsNullable(this.SNSSAI, ueBase.SNSSAI) &&
        equalsNullable(this.DNN, ueBase.DNN) &&
        equalsNullable(this.imSIGroupNAME, ueBase.imSIGroupNAME);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(hashCodeNullable(operationalState), IMSI, hashCodeNullable(numIMSIs), slice, hashCodeNullable(IPV4), hashCodeNullable(IPV6), hashCodeNullable(AMDATA), hashCodeNullable(DEFAULT), hashCodeNullable(uecanSendSNSSAI), hashCodeNullable(AMBRUP), hashCodeNullable(AMBRDW), hashCodeNullable(ipV4count), hashCodeNullable(upUnit), hashCodeNullable(dwUnit), hashCodeNullable(SNSSAI), hashCodeNullable(DNN), hashCodeNullable(imSIGroupNAME));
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
    sb.append("class UEBase {\n");
    sb.append("    operationalState: ").append(toIndentedString(operationalState)).append("\n");
    sb.append("    IMSI: ").append(toIndentedString(IMSI)).append("\n");
    sb.append("    numIMSIs: ").append(toIndentedString(numIMSIs)).append("\n");
    sb.append("    slice: ").append(toIndentedString(slice)).append("\n");
    sb.append("    IPV4: ").append(toIndentedString(IPV4)).append("\n");
    sb.append("    IPV6: ").append(toIndentedString(IPV6)).append("\n");
    sb.append("    AMDATA: ").append(toIndentedString(AMDATA)).append("\n");
    sb.append("    DEFAULT: ").append(toIndentedString(DEFAULT)).append("\n");
    sb.append("    uecanSendSNSSAI: ").append(toIndentedString(uecanSendSNSSAI)).append("\n");
    sb.append("    AMBRUP: ").append(toIndentedString(AMBRUP)).append("\n");
    sb.append("    AMBRDW: ").append(toIndentedString(AMBRDW)).append("\n");
    sb.append("    ipV4count: ").append(toIndentedString(ipV4count)).append("\n");
    sb.append("    upUnit: ").append(toIndentedString(upUnit)).append("\n");
    sb.append("    dwUnit: ").append(toIndentedString(dwUnit)).append("\n");
    sb.append("    SNSSAI: ").append(toIndentedString(SNSSAI)).append("\n");
    sb.append("    DNN: ").append(toIndentedString(DNN)).append("\n");
    sb.append("    imSIGroupNAME: ").append(toIndentedString(imSIGroupNAME)).append("\n");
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

