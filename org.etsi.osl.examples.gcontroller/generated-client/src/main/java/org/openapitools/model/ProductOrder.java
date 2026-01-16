package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openapitools.jackson.nullable.JsonNullable;
import org.openapitools.model.N6Protection;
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
 * ProductOrder
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-02T19:30:38.814036421Z[Europe/Lisbon]", comments = "Generator version: 7.17.0")
public class ProductOrder {

  private JsonNullable<String> id = JsonNullable.<String>undefined();

  private JsonNullable<String> name = JsonNullable.<String>undefined();

  private JsonNullable<String> DNN = JsonNullable.<String>undefined();

  private JsonNullable<String> administrativeState = JsonNullable.<String>undefined();

  private JsonNullable<String> operationalState = JsonNullable.<String>undefined();

  private JsonNullable<String> sst = JsonNullable.<String>undefined();

  private JsonNullable<String> sd = JsonNullable.<String>undefined();

  private JsonNullable<String> dllatency = JsonNullable.<String>undefined();

  private JsonNullable<String> ullatency = JsonNullable.<String>undefined();

  private JsonNullable<String> dlguathptperue = JsonNullable.<String>undefined();

  private JsonNullable<String> ulguathptperue = JsonNullable.<String>undefined();

  private JsonNullable<String> dlmaxthptperue = JsonNullable.<String>undefined();

  private JsonNullable<String> ulmaxthptperue = JsonNullable.<String>undefined();

  private JsonNullable<String> delaytolerance = JsonNullable.<String>undefined();

  private JsonNullable<String> reliability = JsonNullable.<String>undefined();

  private JsonNullable<String> dldeterministiccomm = JsonNullable.<String>undefined();

  private JsonNullable<String> uldeterministiccomm = JsonNullable.<String>undefined();

  @Valid
  private JsonNullable<Map<String, Object>> coverageArea = JsonNullable.<Map<String, Object>>undefined();

  @Valid
  private JsonNullable<List<@Valid N6Protection>> n6protections = JsonNullable.<List<@Valid N6Protection>>undefined();

  @Valid
  private JsonNullable<List<String>> kpis = JsonNullable.<List<String>>undefined();

  public ProductOrder id(String id) {
    this.id = JsonNullable.of(id);
    return this;
  }

  /**
   * Get id
   * @return id
   */
  
  @Schema(name = "id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public JsonNullable<String> getId() {
    return id;
  }

  public void setId(JsonNullable<String> id) {
    this.id = id;
  }

  public ProductOrder name(String name) {
    this.name = JsonNullable.of(name);
    return this;
  }

  /**
   * Get name
   * @return name
   */
  
  @Schema(name = "name", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("name")
  public JsonNullable<String> getName() {
    return name;
  }

  public void setName(JsonNullable<String> name) {
    this.name = name;
  }

  public ProductOrder DNN(String DNN) {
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

  public ProductOrder administrativeState(String administrativeState) {
    this.administrativeState = JsonNullable.of(administrativeState);
    return this;
  }

  /**
   * Get administrativeState
   * @return administrativeState
   */
  
  @Schema(name = "administrative_state", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("administrative_state")
  public JsonNullable<String> getAdministrativeState() {
    return administrativeState;
  }

  public void setAdministrativeState(JsonNullable<String> administrativeState) {
    this.administrativeState = administrativeState;
  }

  public ProductOrder operationalState(String operationalState) {
    this.operationalState = JsonNullable.of(operationalState);
    return this;
  }

  /**
   * Get operationalState
   * @return operationalState
   */
  
  @Schema(name = "operational_state", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("operational_state")
  public JsonNullable<String> getOperationalState() {
    return operationalState;
  }

  public void setOperationalState(JsonNullable<String> operationalState) {
    this.operationalState = operationalState;
  }

  public ProductOrder sst(String sst) {
    this.sst = JsonNullable.of(sst);
    return this;
  }

  /**
   * Get sst
   * @return sst
   */
  
  @Schema(name = "sst", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sst")
  public JsonNullable<String> getSst() {
    return sst;
  }

  public void setSst(JsonNullable<String> sst) {
    this.sst = sst;
  }

  public ProductOrder sd(String sd) {
    this.sd = JsonNullable.of(sd);
    return this;
  }

  /**
   * Get sd
   * @return sd
   */
  
  @Schema(name = "sd", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sd")
  public JsonNullable<String> getSd() {
    return sd;
  }

  public void setSd(JsonNullable<String> sd) {
    this.sd = sd;
  }

  public ProductOrder dllatency(String dllatency) {
    this.dllatency = JsonNullable.of(dllatency);
    return this;
  }

  /**
   * Get dllatency
   * @return dllatency
   */
  
  @Schema(name = "dllatency", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dllatency")
  public JsonNullable<String> getDllatency() {
    return dllatency;
  }

  public void setDllatency(JsonNullable<String> dllatency) {
    this.dllatency = dllatency;
  }

  public ProductOrder ullatency(String ullatency) {
    this.ullatency = JsonNullable.of(ullatency);
    return this;
  }

  /**
   * Get ullatency
   * @return ullatency
   */
  
  @Schema(name = "ullatency", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ullatency")
  public JsonNullable<String> getUllatency() {
    return ullatency;
  }

  public void setUllatency(JsonNullable<String> ullatency) {
    this.ullatency = ullatency;
  }

  public ProductOrder dlguathptperue(String dlguathptperue) {
    this.dlguathptperue = JsonNullable.of(dlguathptperue);
    return this;
  }

  /**
   * Get dlguathptperue
   * @return dlguathptperue
   */
  
  @Schema(name = "dlguathptperue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dlguathptperue")
  public JsonNullable<String> getDlguathptperue() {
    return dlguathptperue;
  }

  public void setDlguathptperue(JsonNullable<String> dlguathptperue) {
    this.dlguathptperue = dlguathptperue;
  }

  public ProductOrder ulguathptperue(String ulguathptperue) {
    this.ulguathptperue = JsonNullable.of(ulguathptperue);
    return this;
  }

  /**
   * Get ulguathptperue
   * @return ulguathptperue
   */
  
  @Schema(name = "ulguathptperue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ulguathptperue")
  public JsonNullable<String> getUlguathptperue() {
    return ulguathptperue;
  }

  public void setUlguathptperue(JsonNullable<String> ulguathptperue) {
    this.ulguathptperue = ulguathptperue;
  }

  public ProductOrder dlmaxthptperue(String dlmaxthptperue) {
    this.dlmaxthptperue = JsonNullable.of(dlmaxthptperue);
    return this;
  }

  /**
   * Get dlmaxthptperue
   * @return dlmaxthptperue
   */
  
  @Schema(name = "dlmaxthptperue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dlmaxthptperue")
  public JsonNullable<String> getDlmaxthptperue() {
    return dlmaxthptperue;
  }

  public void setDlmaxthptperue(JsonNullable<String> dlmaxthptperue) {
    this.dlmaxthptperue = dlmaxthptperue;
  }

  public ProductOrder ulmaxthptperue(String ulmaxthptperue) {
    this.ulmaxthptperue = JsonNullable.of(ulmaxthptperue);
    return this;
  }

  /**
   * Get ulmaxthptperue
   * @return ulmaxthptperue
   */
  
  @Schema(name = "ulmaxthptperue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ulmaxthptperue")
  public JsonNullable<String> getUlmaxthptperue() {
    return ulmaxthptperue;
  }

  public void setUlmaxthptperue(JsonNullable<String> ulmaxthptperue) {
    this.ulmaxthptperue = ulmaxthptperue;
  }

  public ProductOrder delaytolerance(String delaytolerance) {
    this.delaytolerance = JsonNullable.of(delaytolerance);
    return this;
  }

  /**
   * Get delaytolerance
   * @return delaytolerance
   */
  
  @Schema(name = "delaytolerance", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("delaytolerance")
  public JsonNullable<String> getDelaytolerance() {
    return delaytolerance;
  }

  public void setDelaytolerance(JsonNullable<String> delaytolerance) {
    this.delaytolerance = delaytolerance;
  }

  public ProductOrder reliability(String reliability) {
    this.reliability = JsonNullable.of(reliability);
    return this;
  }

  /**
   * Get reliability
   * @return reliability
   */
  
  @Schema(name = "reliability", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("reliability")
  public JsonNullable<String> getReliability() {
    return reliability;
  }

  public void setReliability(JsonNullable<String> reliability) {
    this.reliability = reliability;
  }

  public ProductOrder dldeterministiccomm(String dldeterministiccomm) {
    this.dldeterministiccomm = JsonNullable.of(dldeterministiccomm);
    return this;
  }

  /**
   * Get dldeterministiccomm
   * @return dldeterministiccomm
   */
  
  @Schema(name = "dldeterministiccomm", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dldeterministiccomm")
  public JsonNullable<String> getDldeterministiccomm() {
    return dldeterministiccomm;
  }

  public void setDldeterministiccomm(JsonNullable<String> dldeterministiccomm) {
    this.dldeterministiccomm = dldeterministiccomm;
  }

  public ProductOrder uldeterministiccomm(String uldeterministiccomm) {
    this.uldeterministiccomm = JsonNullable.of(uldeterministiccomm);
    return this;
  }

  /**
   * Get uldeterministiccomm
   * @return uldeterministiccomm
   */
  
  @Schema(name = "uldeterministiccomm", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("uldeterministiccomm")
  public JsonNullable<String> getUldeterministiccomm() {
    return uldeterministiccomm;
  }

  public void setUldeterministiccomm(JsonNullable<String> uldeterministiccomm) {
    this.uldeterministiccomm = uldeterministiccomm;
  }

  public ProductOrder coverageArea(Map<String, Object> coverageArea) {
    this.coverageArea = JsonNullable.of(coverageArea);
    return this;
  }

  public ProductOrder putCoverageAreaItem(String key, Object coverageAreaItem) {
    if (this.coverageArea == null || !this.coverageArea.isPresent()) {
      this.coverageArea = JsonNullable.of(new HashMap<>());
    }
    this.coverageArea.get().put(key, coverageAreaItem);
    return this;
  }

  /**
   * Get coverageArea
   * @return coverageArea
   */
  
  @Schema(name = "coverage_area", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("coverage_area")
  public JsonNullable<Map<String, Object>> getCoverageArea() {
    return coverageArea;
  }

  public void setCoverageArea(JsonNullable<Map<String, Object>> coverageArea) {
    this.coverageArea = coverageArea;
  }

  public ProductOrder n6protections(List<@Valid N6Protection> n6protections) {
    this.n6protections = JsonNullable.of(n6protections);
    return this;
  }

  public ProductOrder addN6protectionsItem(N6Protection n6protectionsItem) {
    if (this.n6protections == null || !this.n6protections.isPresent()) {
      this.n6protections = JsonNullable.of(new ArrayList<>());
    }
    this.n6protections.get().add(n6protectionsItem);
    return this;
  }

  /**
   * Get n6protections
   * @return n6protections
   */
  @Valid 
  @Schema(name = "n6protections", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("n6protections")
  public JsonNullable<List<@Valid N6Protection>> getN6protections() {
    return n6protections;
  }

  public void setN6protections(JsonNullable<List<@Valid N6Protection>> n6protections) {
    this.n6protections = n6protections;
  }

  public ProductOrder kpis(List<String> kpis) {
    this.kpis = JsonNullable.of(kpis);
    return this;
  }

  public ProductOrder addKpisItem(String kpisItem) {
    if (this.kpis == null || !this.kpis.isPresent()) {
      this.kpis = JsonNullable.of(new ArrayList<>());
    }
    this.kpis.get().add(kpisItem);
    return this;
  }

  /**
   * Get kpis
   * @return kpis
   */
  
  @Schema(name = "kpis", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("kpis")
  public JsonNullable<List<String>> getKpis() {
    return kpis;
  }

  public void setKpis(JsonNullable<List<String>> kpis) {
    this.kpis = kpis;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProductOrder productOrder = (ProductOrder) o;
    return equalsNullable(this.id, productOrder.id) &&
        equalsNullable(this.name, productOrder.name) &&
        equalsNullable(this.DNN, productOrder.DNN) &&
        equalsNullable(this.administrativeState, productOrder.administrativeState) &&
        equalsNullable(this.operationalState, productOrder.operationalState) &&
        equalsNullable(this.sst, productOrder.sst) &&
        equalsNullable(this.sd, productOrder.sd) &&
        equalsNullable(this.dllatency, productOrder.dllatency) &&
        equalsNullable(this.ullatency, productOrder.ullatency) &&
        equalsNullable(this.dlguathptperue, productOrder.dlguathptperue) &&
        equalsNullable(this.ulguathptperue, productOrder.ulguathptperue) &&
        equalsNullable(this.dlmaxthptperue, productOrder.dlmaxthptperue) &&
        equalsNullable(this.ulmaxthptperue, productOrder.ulmaxthptperue) &&
        equalsNullable(this.delaytolerance, productOrder.delaytolerance) &&
        equalsNullable(this.reliability, productOrder.reliability) &&
        equalsNullable(this.dldeterministiccomm, productOrder.dldeterministiccomm) &&
        equalsNullable(this.uldeterministiccomm, productOrder.uldeterministiccomm) &&
        equalsNullable(this.coverageArea, productOrder.coverageArea) &&
        equalsNullable(this.n6protections, productOrder.n6protections) &&
        equalsNullable(this.kpis, productOrder.kpis);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(hashCodeNullable(id), hashCodeNullable(name), hashCodeNullable(DNN), hashCodeNullable(administrativeState), hashCodeNullable(operationalState), hashCodeNullable(sst), hashCodeNullable(sd), hashCodeNullable(dllatency), hashCodeNullable(ullatency), hashCodeNullable(dlguathptperue), hashCodeNullable(ulguathptperue), hashCodeNullable(dlmaxthptperue), hashCodeNullable(ulmaxthptperue), hashCodeNullable(delaytolerance), hashCodeNullable(reliability), hashCodeNullable(dldeterministiccomm), hashCodeNullable(uldeterministiccomm), hashCodeNullable(coverageArea), hashCodeNullable(n6protections), hashCodeNullable(kpis));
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
    sb.append("class ProductOrder {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    DNN: ").append(toIndentedString(DNN)).append("\n");
    sb.append("    administrativeState: ").append(toIndentedString(administrativeState)).append("\n");
    sb.append("    operationalState: ").append(toIndentedString(operationalState)).append("\n");
    sb.append("    sst: ").append(toIndentedString(sst)).append("\n");
    sb.append("    sd: ").append(toIndentedString(sd)).append("\n");
    sb.append("    dllatency: ").append(toIndentedString(dllatency)).append("\n");
    sb.append("    ullatency: ").append(toIndentedString(ullatency)).append("\n");
    sb.append("    dlguathptperue: ").append(toIndentedString(dlguathptperue)).append("\n");
    sb.append("    ulguathptperue: ").append(toIndentedString(ulguathptperue)).append("\n");
    sb.append("    dlmaxthptperue: ").append(toIndentedString(dlmaxthptperue)).append("\n");
    sb.append("    ulmaxthptperue: ").append(toIndentedString(ulmaxthptperue)).append("\n");
    sb.append("    delaytolerance: ").append(toIndentedString(delaytolerance)).append("\n");
    sb.append("    reliability: ").append(toIndentedString(reliability)).append("\n");
    sb.append("    dldeterministiccomm: ").append(toIndentedString(dldeterministiccomm)).append("\n");
    sb.append("    uldeterministiccomm: ").append(toIndentedString(uldeterministiccomm)).append("\n");
    sb.append("    coverageArea: ").append(toIndentedString(coverageArea)).append("\n");
    sb.append("    n6protections: ").append(toIndentedString(n6protections)).append("\n");
    sb.append("    kpis: ").append(toIndentedString(kpis)).append("\n");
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

