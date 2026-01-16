package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.jackson.nullable.JsonNullable;
import org.openapitools.model.AdministrativeState;
import org.openapitools.model.DelayTolerance;
import org.openapitools.model.DeterministicCommAvailability;
import org.openapitools.model.EnergyKPI;
import org.openapitools.model.N6Protection;
import org.openapitools.model.Nssaa;
import org.openapitools.model.OperationalState;
import org.openapitools.model.Positioning;
import org.openapitools.model.Positioningfreq;
import org.openapitools.model.Sharing;
import org.openapitools.model.Sliceuse;
import org.openapitools.model.Synchonicity;
import org.openapitools.model.UEmobilityLevel;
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
 * NetworkSliceCreate
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-02T19:30:38.814036421Z[Europe/Lisbon]", comments = "Generator version: 7.17.0")
public class NetworkSliceCreate {

  @Valid
  private List<Object> coverageArea = new ArrayList<>();

  private JsonNullable<Integer> plmnid = JsonNullable.<Integer>undefined();

  private OperationalState operationalState;

  private AdministrativeState administrativeState;

  private Integer sst;

  private String sd;

  private JsonNullable<Integer> prioritylabel = JsonNullable.<Integer>undefined();

  private JsonNullable<Integer> dllatency = JsonNullable.<Integer>undefined();

  private JsonNullable<Integer> ullatency = JsonNullable.<Integer>undefined();

  private JsonNullable<Integer> maxnumberofues = JsonNullable.<Integer>undefined();

  private JsonNullable<BigDecimal> dlguathptperue = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<BigDecimal> ulguathptperue = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<BigDecimal> dlmaxthptperue = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<BigDecimal> ulmaxthptperue = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<BigDecimal> dlguathptperslice = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<BigDecimal> ulguathptperslice = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<BigDecimal> dlmaxthptperslice = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<BigDecimal> ulmaxthptperslice = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<Integer> dlmaxpktsize = JsonNullable.<Integer>undefined();

  private JsonNullable<Integer> ulmaxpktsize = JsonNullable.<Integer>undefined();

  private JsonNullable<Integer> maxnumberofpdusessions = JsonNullable.<Integer>undefined();

  private JsonNullable<String> nroperatingbands = JsonNullable.<String>undefined();

  private JsonNullable<Sliceuse> slicesimultaneoususe = JsonNullable.<Sliceuse>undefined();

  private JsonNullable<DelayTolerance> delaytolerance = JsonNullable.<DelayTolerance>undefined();

  private JsonNullable<EnergyKPI> energyefficiency = JsonNullable.<EnergyKPI>undefined();

  private JsonNullable<Integer> termdensity = JsonNullable.<Integer>undefined();

  private JsonNullable<BigDecimal> activityfactor = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<Sharing> resourcesharinglevel = JsonNullable.<Sharing>undefined();

  private JsonNullable<UEmobilityLevel> uemobilitylevel = JsonNullable.<UEmobilityLevel>undefined();

  private JsonNullable<Integer> uespeed = JsonNullable.<Integer>undefined();

  private JsonNullable<BigDecimal> reliability = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<DeterministicCommAvailability> dldeterministiccomm = JsonNullable.<DeterministicCommAvailability>undefined();

  private JsonNullable<Integer> dldeterminperiodicity = JsonNullable.<Integer>undefined();

  private JsonNullable<DeterministicCommAvailability> uldeterministiccomm = JsonNullable.<DeterministicCommAvailability>undefined();

  private JsonNullable<Integer> uldeterminperiodicity = JsonNullable.<Integer>undefined();

  private JsonNullable<BigDecimal> survivaltime = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<Positioning> positioningtype = JsonNullable.<Positioning>undefined();

  private JsonNullable<Positioningfreq> positioningfrequency = JsonNullable.<Positioningfreq>undefined();

  private JsonNullable<BigDecimal> positioningaccuracy = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<Synchonicity> synchronicitysupport = JsonNullable.<Synchonicity>undefined();

  private JsonNullable<BigDecimal> synchronicityaccuracy = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<Nssaa> nssaasupport = JsonNullable.<Nssaa>undefined();

  @Valid
  private JsonNullable<List<@Valid N6Protection>> n6protection = JsonNullable.<List<@Valid N6Protection>>undefined();

  private String dnn;

  private JsonNullable<String> name = JsonNullable.<String>undefined();

  private String id;

  public NetworkSliceCreate() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public NetworkSliceCreate(List<Object> coverageArea, OperationalState operationalState, AdministrativeState administrativeState, Integer sst, String sd, String dnn, String id) {
    this.coverageArea = coverageArea;
    this.operationalState = operationalState;
    this.administrativeState = administrativeState;
    this.sst = sst;
    this.sd = sd;
    this.dnn = dnn;
    this.id = id;
  }

  public NetworkSliceCreate coverageArea(List<Object> coverageArea) {
    this.coverageArea = coverageArea;
    return this;
  }

  public NetworkSliceCreate addCoverageAreaItem(Object coverageAreaItem) {
    if (this.coverageArea == null) {
      this.coverageArea = new ArrayList<>();
    }
    this.coverageArea.add(coverageAreaItem);
    return this;
  }

  /**
   * Get coverageArea
   * @return coverageArea
   */
  @NotNull 
  @Schema(name = "coverage_area", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("coverage_area")
  public List<Object> getCoverageArea() {
    return coverageArea;
  }

  public void setCoverageArea(List<Object> coverageArea) {
    this.coverageArea = coverageArea;
  }

  public NetworkSliceCreate plmnid(Integer plmnid) {
    this.plmnid = JsonNullable.of(plmnid);
    return this;
  }

  /**
   * Get plmnid
   * @return plmnid
   */
  
  @Schema(name = "plmnid", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("plmnid")
  public JsonNullable<Integer> getPlmnid() {
    return plmnid;
  }

  public void setPlmnid(JsonNullable<Integer> plmnid) {
    this.plmnid = plmnid;
  }

  public NetworkSliceCreate operationalState(OperationalState operationalState) {
    this.operationalState = operationalState;
    return this;
  }

  /**
   * Get operationalState
   * @return operationalState
   */
  @NotNull @Valid 
  @Schema(name = "operational_state", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("operational_state")
  public OperationalState getOperationalState() {
    return operationalState;
  }

  public void setOperationalState(OperationalState operationalState) {
    this.operationalState = operationalState;
  }

  public NetworkSliceCreate administrativeState(AdministrativeState administrativeState) {
    this.administrativeState = administrativeState;
    return this;
  }

  /**
   * Get administrativeState
   * @return administrativeState
   */
  @NotNull @Valid 
  @Schema(name = "administrative_state", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("administrative_state")
  public AdministrativeState getAdministrativeState() {
    return administrativeState;
  }

  public void setAdministrativeState(AdministrativeState administrativeState) {
    this.administrativeState = administrativeState;
  }

  public NetworkSliceCreate sst(Integer sst) {
    this.sst = sst;
    return this;
  }

  /**
   * Get sst
   * @return sst
   */
  @NotNull 
  @Schema(name = "sst", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("sst")
  public Integer getSst() {
    return sst;
  }

  public void setSst(Integer sst) {
    this.sst = sst;
  }

  public NetworkSliceCreate sd(String sd) {
    this.sd = sd;
    return this;
  }

  /**
   * Get sd
   * @return sd
   */
  @NotNull 
  @Schema(name = "sd", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("sd")
  public String getSd() {
    return sd;
  }

  public void setSd(String sd) {
    this.sd = sd;
  }

  public NetworkSliceCreate prioritylabel(Integer prioritylabel) {
    this.prioritylabel = JsonNullable.of(prioritylabel);
    return this;
  }

  /**
   * Get prioritylabel
   * @return prioritylabel
   */
  
  @Schema(name = "prioritylabel", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("prioritylabel")
  public JsonNullable<Integer> getPrioritylabel() {
    return prioritylabel;
  }

  public void setPrioritylabel(JsonNullable<Integer> prioritylabel) {
    this.prioritylabel = prioritylabel;
  }

  public NetworkSliceCreate dllatency(Integer dllatency) {
    this.dllatency = JsonNullable.of(dllatency);
    return this;
  }

  /**
   * Get dllatency
   * @return dllatency
   */
  
  @Schema(name = "dllatency", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dllatency")
  public JsonNullable<Integer> getDllatency() {
    return dllatency;
  }

  public void setDllatency(JsonNullable<Integer> dllatency) {
    this.dllatency = dllatency;
  }

  public NetworkSliceCreate ullatency(Integer ullatency) {
    this.ullatency = JsonNullable.of(ullatency);
    return this;
  }

  /**
   * Get ullatency
   * @return ullatency
   */
  
  @Schema(name = "ullatency", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ullatency")
  public JsonNullable<Integer> getUllatency() {
    return ullatency;
  }

  public void setUllatency(JsonNullable<Integer> ullatency) {
    this.ullatency = ullatency;
  }

  public NetworkSliceCreate maxnumberofues(Integer maxnumberofues) {
    this.maxnumberofues = JsonNullable.of(maxnumberofues);
    return this;
  }

  /**
   * Get maxnumberofues
   * @return maxnumberofues
   */
  
  @Schema(name = "maxnumberofues", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("maxnumberofues")
  public JsonNullable<Integer> getMaxnumberofues() {
    return maxnumberofues;
  }

  public void setMaxnumberofues(JsonNullable<Integer> maxnumberofues) {
    this.maxnumberofues = maxnumberofues;
  }

  public NetworkSliceCreate dlguathptperue(BigDecimal dlguathptperue) {
    this.dlguathptperue = JsonNullable.of(dlguathptperue);
    return this;
  }

  /**
   * Get dlguathptperue
   * @return dlguathptperue
   */
  @Valid 
  @Schema(name = "dlguathptperue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dlguathptperue")
  public JsonNullable<BigDecimal> getDlguathptperue() {
    return dlguathptperue;
  }

  public void setDlguathptperue(JsonNullable<BigDecimal> dlguathptperue) {
    this.dlguathptperue = dlguathptperue;
  }

  public NetworkSliceCreate ulguathptperue(BigDecimal ulguathptperue) {
    this.ulguathptperue = JsonNullable.of(ulguathptperue);
    return this;
  }

  /**
   * Get ulguathptperue
   * @return ulguathptperue
   */
  @Valid 
  @Schema(name = "ulguathptperue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ulguathptperue")
  public JsonNullable<BigDecimal> getUlguathptperue() {
    return ulguathptperue;
  }

  public void setUlguathptperue(JsonNullable<BigDecimal> ulguathptperue) {
    this.ulguathptperue = ulguathptperue;
  }

  public NetworkSliceCreate dlmaxthptperue(BigDecimal dlmaxthptperue) {
    this.dlmaxthptperue = JsonNullable.of(dlmaxthptperue);
    return this;
  }

  /**
   * Get dlmaxthptperue
   * @return dlmaxthptperue
   */
  @Valid 
  @Schema(name = "dlmaxthptperue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dlmaxthptperue")
  public JsonNullable<BigDecimal> getDlmaxthptperue() {
    return dlmaxthptperue;
  }

  public void setDlmaxthptperue(JsonNullable<BigDecimal> dlmaxthptperue) {
    this.dlmaxthptperue = dlmaxthptperue;
  }

  public NetworkSliceCreate ulmaxthptperue(BigDecimal ulmaxthptperue) {
    this.ulmaxthptperue = JsonNullable.of(ulmaxthptperue);
    return this;
  }

  /**
   * Get ulmaxthptperue
   * @return ulmaxthptperue
   */
  @Valid 
  @Schema(name = "ulmaxthptperue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ulmaxthptperue")
  public JsonNullable<BigDecimal> getUlmaxthptperue() {
    return ulmaxthptperue;
  }

  public void setUlmaxthptperue(JsonNullable<BigDecimal> ulmaxthptperue) {
    this.ulmaxthptperue = ulmaxthptperue;
  }

  public NetworkSliceCreate dlguathptperslice(BigDecimal dlguathptperslice) {
    this.dlguathptperslice = JsonNullable.of(dlguathptperslice);
    return this;
  }

  /**
   * Get dlguathptperslice
   * @return dlguathptperslice
   */
  @Valid 
  @Schema(name = "dlguathptperslice", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dlguathptperslice")
  public JsonNullable<BigDecimal> getDlguathptperslice() {
    return dlguathptperslice;
  }

  public void setDlguathptperslice(JsonNullable<BigDecimal> dlguathptperslice) {
    this.dlguathptperslice = dlguathptperslice;
  }

  public NetworkSliceCreate ulguathptperslice(BigDecimal ulguathptperslice) {
    this.ulguathptperslice = JsonNullable.of(ulguathptperslice);
    return this;
  }

  /**
   * Get ulguathptperslice
   * @return ulguathptperslice
   */
  @Valid 
  @Schema(name = "ulguathptperslice", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ulguathptperslice")
  public JsonNullable<BigDecimal> getUlguathptperslice() {
    return ulguathptperslice;
  }

  public void setUlguathptperslice(JsonNullable<BigDecimal> ulguathptperslice) {
    this.ulguathptperslice = ulguathptperslice;
  }

  public NetworkSliceCreate dlmaxthptperslice(BigDecimal dlmaxthptperslice) {
    this.dlmaxthptperslice = JsonNullable.of(dlmaxthptperslice);
    return this;
  }

  /**
   * Get dlmaxthptperslice
   * @return dlmaxthptperslice
   */
  @Valid 
  @Schema(name = "dlmaxthptperslice", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dlmaxthptperslice")
  public JsonNullable<BigDecimal> getDlmaxthptperslice() {
    return dlmaxthptperslice;
  }

  public void setDlmaxthptperslice(JsonNullable<BigDecimal> dlmaxthptperslice) {
    this.dlmaxthptperslice = dlmaxthptperslice;
  }

  public NetworkSliceCreate ulmaxthptperslice(BigDecimal ulmaxthptperslice) {
    this.ulmaxthptperslice = JsonNullable.of(ulmaxthptperslice);
    return this;
  }

  /**
   * Get ulmaxthptperslice
   * @return ulmaxthptperslice
   */
  @Valid 
  @Schema(name = "ulmaxthptperslice", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ulmaxthptperslice")
  public JsonNullable<BigDecimal> getUlmaxthptperslice() {
    return ulmaxthptperslice;
  }

  public void setUlmaxthptperslice(JsonNullable<BigDecimal> ulmaxthptperslice) {
    this.ulmaxthptperslice = ulmaxthptperslice;
  }

  public NetworkSliceCreate dlmaxpktsize(Integer dlmaxpktsize) {
    this.dlmaxpktsize = JsonNullable.of(dlmaxpktsize);
    return this;
  }

  /**
   * Get dlmaxpktsize
   * @return dlmaxpktsize
   */
  
  @Schema(name = "dlmaxpktsize", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dlmaxpktsize")
  public JsonNullable<Integer> getDlmaxpktsize() {
    return dlmaxpktsize;
  }

  public void setDlmaxpktsize(JsonNullable<Integer> dlmaxpktsize) {
    this.dlmaxpktsize = dlmaxpktsize;
  }

  public NetworkSliceCreate ulmaxpktsize(Integer ulmaxpktsize) {
    this.ulmaxpktsize = JsonNullable.of(ulmaxpktsize);
    return this;
  }

  /**
   * Get ulmaxpktsize
   * @return ulmaxpktsize
   */
  
  @Schema(name = "ulmaxpktsize", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ulmaxpktsize")
  public JsonNullable<Integer> getUlmaxpktsize() {
    return ulmaxpktsize;
  }

  public void setUlmaxpktsize(JsonNullable<Integer> ulmaxpktsize) {
    this.ulmaxpktsize = ulmaxpktsize;
  }

  public NetworkSliceCreate maxnumberofpdusessions(Integer maxnumberofpdusessions) {
    this.maxnumberofpdusessions = JsonNullable.of(maxnumberofpdusessions);
    return this;
  }

  /**
   * Get maxnumberofpdusessions
   * @return maxnumberofpdusessions
   */
  
  @Schema(name = "maxnumberofpdusessions", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("maxnumberofpdusessions")
  public JsonNullable<Integer> getMaxnumberofpdusessions() {
    return maxnumberofpdusessions;
  }

  public void setMaxnumberofpdusessions(JsonNullable<Integer> maxnumberofpdusessions) {
    this.maxnumberofpdusessions = maxnumberofpdusessions;
  }

  public NetworkSliceCreate nroperatingbands(String nroperatingbands) {
    this.nroperatingbands = JsonNullable.of(nroperatingbands);
    return this;
  }

  /**
   * Get nroperatingbands
   * @return nroperatingbands
   */
  
  @Schema(name = "nroperatingbands", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("nroperatingbands")
  public JsonNullable<String> getNroperatingbands() {
    return nroperatingbands;
  }

  public void setNroperatingbands(JsonNullable<String> nroperatingbands) {
    this.nroperatingbands = nroperatingbands;
  }

  public NetworkSliceCreate slicesimultaneoususe(Sliceuse slicesimultaneoususe) {
    this.slicesimultaneoususe = JsonNullable.of(slicesimultaneoususe);
    return this;
  }

  /**
   * Get slicesimultaneoususe
   * @return slicesimultaneoususe
   */
  @Valid 
  @Schema(name = "slicesimultaneoususe", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("slicesimultaneoususe")
  public JsonNullable<Sliceuse> getSlicesimultaneoususe() {
    return slicesimultaneoususe;
  }

  public void setSlicesimultaneoususe(JsonNullable<Sliceuse> slicesimultaneoususe) {
    this.slicesimultaneoususe = slicesimultaneoususe;
  }

  public NetworkSliceCreate delaytolerance(DelayTolerance delaytolerance) {
    this.delaytolerance = JsonNullable.of(delaytolerance);
    return this;
  }

  /**
   * Get delaytolerance
   * @return delaytolerance
   */
  @Valid 
  @Schema(name = "delaytolerance", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("delaytolerance")
  public JsonNullable<DelayTolerance> getDelaytolerance() {
    return delaytolerance;
  }

  public void setDelaytolerance(JsonNullable<DelayTolerance> delaytolerance) {
    this.delaytolerance = delaytolerance;
  }

  public NetworkSliceCreate energyefficiency(EnergyKPI energyefficiency) {
    this.energyefficiency = JsonNullable.of(energyefficiency);
    return this;
  }

  /**
   * Get energyefficiency
   * @return energyefficiency
   */
  @Valid 
  @Schema(name = "energyefficiency", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("energyefficiency")
  public JsonNullable<EnergyKPI> getEnergyefficiency() {
    return energyefficiency;
  }

  public void setEnergyefficiency(JsonNullable<EnergyKPI> energyefficiency) {
    this.energyefficiency = energyefficiency;
  }

  public NetworkSliceCreate termdensity(Integer termdensity) {
    this.termdensity = JsonNullable.of(termdensity);
    return this;
  }

  /**
   * Get termdensity
   * @return termdensity
   */
  
  @Schema(name = "termdensity", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("termdensity")
  public JsonNullable<Integer> getTermdensity() {
    return termdensity;
  }

  public void setTermdensity(JsonNullable<Integer> termdensity) {
    this.termdensity = termdensity;
  }

  public NetworkSliceCreate activityfactor(BigDecimal activityfactor) {
    this.activityfactor = JsonNullable.of(activityfactor);
    return this;
  }

  /**
   * Get activityfactor
   * @return activityfactor
   */
  @Valid 
  @Schema(name = "activityfactor", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("activityfactor")
  public JsonNullable<BigDecimal> getActivityfactor() {
    return activityfactor;
  }

  public void setActivityfactor(JsonNullable<BigDecimal> activityfactor) {
    this.activityfactor = activityfactor;
  }

  public NetworkSliceCreate resourcesharinglevel(Sharing resourcesharinglevel) {
    this.resourcesharinglevel = JsonNullable.of(resourcesharinglevel);
    return this;
  }

  /**
   * Get resourcesharinglevel
   * @return resourcesharinglevel
   */
  @Valid 
  @Schema(name = "resourcesharinglevel", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("resourcesharinglevel")
  public JsonNullable<Sharing> getResourcesharinglevel() {
    return resourcesharinglevel;
  }

  public void setResourcesharinglevel(JsonNullable<Sharing> resourcesharinglevel) {
    this.resourcesharinglevel = resourcesharinglevel;
  }

  public NetworkSliceCreate uemobilitylevel(UEmobilityLevel uemobilitylevel) {
    this.uemobilitylevel = JsonNullable.of(uemobilitylevel);
    return this;
  }

  /**
   * Get uemobilitylevel
   * @return uemobilitylevel
   */
  @Valid 
  @Schema(name = "uemobilitylevel", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("uemobilitylevel")
  public JsonNullable<UEmobilityLevel> getUemobilitylevel() {
    return uemobilitylevel;
  }

  public void setUemobilitylevel(JsonNullable<UEmobilityLevel> uemobilitylevel) {
    this.uemobilitylevel = uemobilitylevel;
  }

  public NetworkSliceCreate uespeed(Integer uespeed) {
    this.uespeed = JsonNullable.of(uespeed);
    return this;
  }

  /**
   * Get uespeed
   * @return uespeed
   */
  
  @Schema(name = "uespeed", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("uespeed")
  public JsonNullable<Integer> getUespeed() {
    return uespeed;
  }

  public void setUespeed(JsonNullable<Integer> uespeed) {
    this.uespeed = uespeed;
  }

  public NetworkSliceCreate reliability(BigDecimal reliability) {
    this.reliability = JsonNullable.of(reliability);
    return this;
  }

  /**
   * Get reliability
   * @return reliability
   */
  @Valid 
  @Schema(name = "reliability", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("reliability")
  public JsonNullable<BigDecimal> getReliability() {
    return reliability;
  }

  public void setReliability(JsonNullable<BigDecimal> reliability) {
    this.reliability = reliability;
  }

  public NetworkSliceCreate dldeterministiccomm(DeterministicCommAvailability dldeterministiccomm) {
    this.dldeterministiccomm = JsonNullable.of(dldeterministiccomm);
    return this;
  }

  /**
   * Get dldeterministiccomm
   * @return dldeterministiccomm
   */
  @Valid 
  @Schema(name = "dldeterministiccomm", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dldeterministiccomm")
  public JsonNullable<DeterministicCommAvailability> getDldeterministiccomm() {
    return dldeterministiccomm;
  }

  public void setDldeterministiccomm(JsonNullable<DeterministicCommAvailability> dldeterministiccomm) {
    this.dldeterministiccomm = dldeterministiccomm;
  }

  public NetworkSliceCreate dldeterminperiodicity(Integer dldeterminperiodicity) {
    this.dldeterminperiodicity = JsonNullable.of(dldeterminperiodicity);
    return this;
  }

  /**
   * Get dldeterminperiodicity
   * @return dldeterminperiodicity
   */
  
  @Schema(name = "dldeterminperiodicity", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dldeterminperiodicity")
  public JsonNullable<Integer> getDldeterminperiodicity() {
    return dldeterminperiodicity;
  }

  public void setDldeterminperiodicity(JsonNullable<Integer> dldeterminperiodicity) {
    this.dldeterminperiodicity = dldeterminperiodicity;
  }

  public NetworkSliceCreate uldeterministiccomm(DeterministicCommAvailability uldeterministiccomm) {
    this.uldeterministiccomm = JsonNullable.of(uldeterministiccomm);
    return this;
  }

  /**
   * Get uldeterministiccomm
   * @return uldeterministiccomm
   */
  @Valid 
  @Schema(name = "uldeterministiccomm", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("uldeterministiccomm")
  public JsonNullable<DeterministicCommAvailability> getUldeterministiccomm() {
    return uldeterministiccomm;
  }

  public void setUldeterministiccomm(JsonNullable<DeterministicCommAvailability> uldeterministiccomm) {
    this.uldeterministiccomm = uldeterministiccomm;
  }

  public NetworkSliceCreate uldeterminperiodicity(Integer uldeterminperiodicity) {
    this.uldeterminperiodicity = JsonNullable.of(uldeterminperiodicity);
    return this;
  }

  /**
   * Get uldeterminperiodicity
   * @return uldeterminperiodicity
   */
  
  @Schema(name = "uldeterminperiodicity", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("uldeterminperiodicity")
  public JsonNullable<Integer> getUldeterminperiodicity() {
    return uldeterminperiodicity;
  }

  public void setUldeterminperiodicity(JsonNullable<Integer> uldeterminperiodicity) {
    this.uldeterminperiodicity = uldeterminperiodicity;
  }

  public NetworkSliceCreate survivaltime(BigDecimal survivaltime) {
    this.survivaltime = JsonNullable.of(survivaltime);
    return this;
  }

  /**
   * Get survivaltime
   * @return survivaltime
   */
  @Valid 
  @Schema(name = "survivaltime", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("survivaltime")
  public JsonNullable<BigDecimal> getSurvivaltime() {
    return survivaltime;
  }

  public void setSurvivaltime(JsonNullable<BigDecimal> survivaltime) {
    this.survivaltime = survivaltime;
  }

  public NetworkSliceCreate positioningtype(Positioning positioningtype) {
    this.positioningtype = JsonNullable.of(positioningtype);
    return this;
  }

  /**
   * Get positioningtype
   * @return positioningtype
   */
  @Valid 
  @Schema(name = "positioningtype", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("positioningtype")
  public JsonNullable<Positioning> getPositioningtype() {
    return positioningtype;
  }

  public void setPositioningtype(JsonNullable<Positioning> positioningtype) {
    this.positioningtype = positioningtype;
  }

  public NetworkSliceCreate positioningfrequency(Positioningfreq positioningfrequency) {
    this.positioningfrequency = JsonNullable.of(positioningfrequency);
    return this;
  }

  /**
   * Get positioningfrequency
   * @return positioningfrequency
   */
  @Valid 
  @Schema(name = "positioningfrequency", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("positioningfrequency")
  public JsonNullable<Positioningfreq> getPositioningfrequency() {
    return positioningfrequency;
  }

  public void setPositioningfrequency(JsonNullable<Positioningfreq> positioningfrequency) {
    this.positioningfrequency = positioningfrequency;
  }

  public NetworkSliceCreate positioningaccuracy(BigDecimal positioningaccuracy) {
    this.positioningaccuracy = JsonNullable.of(positioningaccuracy);
    return this;
  }

  /**
   * Get positioningaccuracy
   * @return positioningaccuracy
   */
  @Valid 
  @Schema(name = "positioningaccuracy", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("positioningaccuracy")
  public JsonNullable<BigDecimal> getPositioningaccuracy() {
    return positioningaccuracy;
  }

  public void setPositioningaccuracy(JsonNullable<BigDecimal> positioningaccuracy) {
    this.positioningaccuracy = positioningaccuracy;
  }

  public NetworkSliceCreate synchronicitysupport(Synchonicity synchronicitysupport) {
    this.synchronicitysupport = JsonNullable.of(synchronicitysupport);
    return this;
  }

  /**
   * Get synchronicitysupport
   * @return synchronicitysupport
   */
  @Valid 
  @Schema(name = "synchronicitysupport", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("synchronicitysupport")
  public JsonNullable<Synchonicity> getSynchronicitysupport() {
    return synchronicitysupport;
  }

  public void setSynchronicitysupport(JsonNullable<Synchonicity> synchronicitysupport) {
    this.synchronicitysupport = synchronicitysupport;
  }

  public NetworkSliceCreate synchronicityaccuracy(BigDecimal synchronicityaccuracy) {
    this.synchronicityaccuracy = JsonNullable.of(synchronicityaccuracy);
    return this;
  }

  /**
   * Get synchronicityaccuracy
   * @return synchronicityaccuracy
   */
  @Valid 
  @Schema(name = "synchronicityaccuracy", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("synchronicityaccuracy")
  public JsonNullable<BigDecimal> getSynchronicityaccuracy() {
    return synchronicityaccuracy;
  }

  public void setSynchronicityaccuracy(JsonNullable<BigDecimal> synchronicityaccuracy) {
    this.synchronicityaccuracy = synchronicityaccuracy;
  }

  public NetworkSliceCreate nssaasupport(Nssaa nssaasupport) {
    this.nssaasupport = JsonNullable.of(nssaasupport);
    return this;
  }

  /**
   * Get nssaasupport
   * @return nssaasupport
   */
  @Valid 
  @Schema(name = "nssaasupport", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("nssaasupport")
  public JsonNullable<Nssaa> getNssaasupport() {
    return nssaasupport;
  }

  public void setNssaasupport(JsonNullable<Nssaa> nssaasupport) {
    this.nssaasupport = nssaasupport;
  }

  public NetworkSliceCreate n6protection(List<@Valid N6Protection> n6protection) {
    this.n6protection = JsonNullable.of(n6protection);
    return this;
  }

  public NetworkSliceCreate addN6protectionItem(N6Protection n6protectionItem) {
    if (this.n6protection == null || !this.n6protection.isPresent()) {
      this.n6protection = JsonNullable.of(new ArrayList<>());
    }
    this.n6protection.get().add(n6protectionItem);
    return this;
  }

  /**
   * Get n6protection
   * @return n6protection
   */
  @Valid 
  @Schema(name = "n6protection", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("n6protection")
  public JsonNullable<List<@Valid N6Protection>> getN6protection() {
    return n6protection;
  }

  public void setN6protection(JsonNullable<List<@Valid N6Protection>> n6protection) {
    this.n6protection = n6protection;
  }

  public NetworkSliceCreate dnn(String dnn) {
    this.dnn = dnn;
    return this;
  }

  /**
   * Get dnn
   * @return dnn
   */
  @NotNull 
  @Schema(name = "dnn", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("dnn")
  public String getDnn() {
    return dnn;
  }

  public void setDnn(String dnn) {
    this.dnn = dnn;
  }

  public NetworkSliceCreate name(String name) {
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

  public NetworkSliceCreate id(String id) {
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
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    NetworkSliceCreate networkSliceCreate = (NetworkSliceCreate) o;
    return Objects.equals(this.coverageArea, networkSliceCreate.coverageArea) &&
        equalsNullable(this.plmnid, networkSliceCreate.plmnid) &&
        Objects.equals(this.operationalState, networkSliceCreate.operationalState) &&
        Objects.equals(this.administrativeState, networkSliceCreate.administrativeState) &&
        Objects.equals(this.sst, networkSliceCreate.sst) &&
        Objects.equals(this.sd, networkSliceCreate.sd) &&
        equalsNullable(this.prioritylabel, networkSliceCreate.prioritylabel) &&
        equalsNullable(this.dllatency, networkSliceCreate.dllatency) &&
        equalsNullable(this.ullatency, networkSliceCreate.ullatency) &&
        equalsNullable(this.maxnumberofues, networkSliceCreate.maxnumberofues) &&
        equalsNullable(this.dlguathptperue, networkSliceCreate.dlguathptperue) &&
        equalsNullable(this.ulguathptperue, networkSliceCreate.ulguathptperue) &&
        equalsNullable(this.dlmaxthptperue, networkSliceCreate.dlmaxthptperue) &&
        equalsNullable(this.ulmaxthptperue, networkSliceCreate.ulmaxthptperue) &&
        equalsNullable(this.dlguathptperslice, networkSliceCreate.dlguathptperslice) &&
        equalsNullable(this.ulguathptperslice, networkSliceCreate.ulguathptperslice) &&
        equalsNullable(this.dlmaxthptperslice, networkSliceCreate.dlmaxthptperslice) &&
        equalsNullable(this.ulmaxthptperslice, networkSliceCreate.ulmaxthptperslice) &&
        equalsNullable(this.dlmaxpktsize, networkSliceCreate.dlmaxpktsize) &&
        equalsNullable(this.ulmaxpktsize, networkSliceCreate.ulmaxpktsize) &&
        equalsNullable(this.maxnumberofpdusessions, networkSliceCreate.maxnumberofpdusessions) &&
        equalsNullable(this.nroperatingbands, networkSliceCreate.nroperatingbands) &&
        equalsNullable(this.slicesimultaneoususe, networkSliceCreate.slicesimultaneoususe) &&
        equalsNullable(this.delaytolerance, networkSliceCreate.delaytolerance) &&
        equalsNullable(this.energyefficiency, networkSliceCreate.energyefficiency) &&
        equalsNullable(this.termdensity, networkSliceCreate.termdensity) &&
        equalsNullable(this.activityfactor, networkSliceCreate.activityfactor) &&
        equalsNullable(this.resourcesharinglevel, networkSliceCreate.resourcesharinglevel) &&
        equalsNullable(this.uemobilitylevel, networkSliceCreate.uemobilitylevel) &&
        equalsNullable(this.uespeed, networkSliceCreate.uespeed) &&
        equalsNullable(this.reliability, networkSliceCreate.reliability) &&
        equalsNullable(this.dldeterministiccomm, networkSliceCreate.dldeterministiccomm) &&
        equalsNullable(this.dldeterminperiodicity, networkSliceCreate.dldeterminperiodicity) &&
        equalsNullable(this.uldeterministiccomm, networkSliceCreate.uldeterministiccomm) &&
        equalsNullable(this.uldeterminperiodicity, networkSliceCreate.uldeterminperiodicity) &&
        equalsNullable(this.survivaltime, networkSliceCreate.survivaltime) &&
        equalsNullable(this.positioningtype, networkSliceCreate.positioningtype) &&
        equalsNullable(this.positioningfrequency, networkSliceCreate.positioningfrequency) &&
        equalsNullable(this.positioningaccuracy, networkSliceCreate.positioningaccuracy) &&
        equalsNullable(this.synchronicitysupport, networkSliceCreate.synchronicitysupport) &&
        equalsNullable(this.synchronicityaccuracy, networkSliceCreate.synchronicityaccuracy) &&
        equalsNullable(this.nssaasupport, networkSliceCreate.nssaasupport) &&
        equalsNullable(this.n6protection, networkSliceCreate.n6protection) &&
        Objects.equals(this.dnn, networkSliceCreate.dnn) &&
        equalsNullable(this.name, networkSliceCreate.name) &&
        Objects.equals(this.id, networkSliceCreate.id);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(coverageArea, hashCodeNullable(plmnid), operationalState, administrativeState, sst, sd, hashCodeNullable(prioritylabel), hashCodeNullable(dllatency), hashCodeNullable(ullatency), hashCodeNullable(maxnumberofues), hashCodeNullable(dlguathptperue), hashCodeNullable(ulguathptperue), hashCodeNullable(dlmaxthptperue), hashCodeNullable(ulmaxthptperue), hashCodeNullable(dlguathptperslice), hashCodeNullable(ulguathptperslice), hashCodeNullable(dlmaxthptperslice), hashCodeNullable(ulmaxthptperslice), hashCodeNullable(dlmaxpktsize), hashCodeNullable(ulmaxpktsize), hashCodeNullable(maxnumberofpdusessions), hashCodeNullable(nroperatingbands), hashCodeNullable(slicesimultaneoususe), hashCodeNullable(delaytolerance), hashCodeNullable(energyefficiency), hashCodeNullable(termdensity), hashCodeNullable(activityfactor), hashCodeNullable(resourcesharinglevel), hashCodeNullable(uemobilitylevel), hashCodeNullable(uespeed), hashCodeNullable(reliability), hashCodeNullable(dldeterministiccomm), hashCodeNullable(dldeterminperiodicity), hashCodeNullable(uldeterministiccomm), hashCodeNullable(uldeterminperiodicity), hashCodeNullable(survivaltime), hashCodeNullable(positioningtype), hashCodeNullable(positioningfrequency), hashCodeNullable(positioningaccuracy), hashCodeNullable(synchronicitysupport), hashCodeNullable(synchronicityaccuracy), hashCodeNullable(nssaasupport), hashCodeNullable(n6protection), dnn, hashCodeNullable(name), id);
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
    sb.append("class NetworkSliceCreate {\n");
    sb.append("    coverageArea: ").append(toIndentedString(coverageArea)).append("\n");
    sb.append("    plmnid: ").append(toIndentedString(plmnid)).append("\n");
    sb.append("    operationalState: ").append(toIndentedString(operationalState)).append("\n");
    sb.append("    administrativeState: ").append(toIndentedString(administrativeState)).append("\n");
    sb.append("    sst: ").append(toIndentedString(sst)).append("\n");
    sb.append("    sd: ").append(toIndentedString(sd)).append("\n");
    sb.append("    prioritylabel: ").append(toIndentedString(prioritylabel)).append("\n");
    sb.append("    dllatency: ").append(toIndentedString(dllatency)).append("\n");
    sb.append("    ullatency: ").append(toIndentedString(ullatency)).append("\n");
    sb.append("    maxnumberofues: ").append(toIndentedString(maxnumberofues)).append("\n");
    sb.append("    dlguathptperue: ").append(toIndentedString(dlguathptperue)).append("\n");
    sb.append("    ulguathptperue: ").append(toIndentedString(ulguathptperue)).append("\n");
    sb.append("    dlmaxthptperue: ").append(toIndentedString(dlmaxthptperue)).append("\n");
    sb.append("    ulmaxthptperue: ").append(toIndentedString(ulmaxthptperue)).append("\n");
    sb.append("    dlguathptperslice: ").append(toIndentedString(dlguathptperslice)).append("\n");
    sb.append("    ulguathptperslice: ").append(toIndentedString(ulguathptperslice)).append("\n");
    sb.append("    dlmaxthptperslice: ").append(toIndentedString(dlmaxthptperslice)).append("\n");
    sb.append("    ulmaxthptperslice: ").append(toIndentedString(ulmaxthptperslice)).append("\n");
    sb.append("    dlmaxpktsize: ").append(toIndentedString(dlmaxpktsize)).append("\n");
    sb.append("    ulmaxpktsize: ").append(toIndentedString(ulmaxpktsize)).append("\n");
    sb.append("    maxnumberofpdusessions: ").append(toIndentedString(maxnumberofpdusessions)).append("\n");
    sb.append("    nroperatingbands: ").append(toIndentedString(nroperatingbands)).append("\n");
    sb.append("    slicesimultaneoususe: ").append(toIndentedString(slicesimultaneoususe)).append("\n");
    sb.append("    delaytolerance: ").append(toIndentedString(delaytolerance)).append("\n");
    sb.append("    energyefficiency: ").append(toIndentedString(energyefficiency)).append("\n");
    sb.append("    termdensity: ").append(toIndentedString(termdensity)).append("\n");
    sb.append("    activityfactor: ").append(toIndentedString(activityfactor)).append("\n");
    sb.append("    resourcesharinglevel: ").append(toIndentedString(resourcesharinglevel)).append("\n");
    sb.append("    uemobilitylevel: ").append(toIndentedString(uemobilitylevel)).append("\n");
    sb.append("    uespeed: ").append(toIndentedString(uespeed)).append("\n");
    sb.append("    reliability: ").append(toIndentedString(reliability)).append("\n");
    sb.append("    dldeterministiccomm: ").append(toIndentedString(dldeterministiccomm)).append("\n");
    sb.append("    dldeterminperiodicity: ").append(toIndentedString(dldeterminperiodicity)).append("\n");
    sb.append("    uldeterministiccomm: ").append(toIndentedString(uldeterministiccomm)).append("\n");
    sb.append("    uldeterminperiodicity: ").append(toIndentedString(uldeterminperiodicity)).append("\n");
    sb.append("    survivaltime: ").append(toIndentedString(survivaltime)).append("\n");
    sb.append("    positioningtype: ").append(toIndentedString(positioningtype)).append("\n");
    sb.append("    positioningfrequency: ").append(toIndentedString(positioningfrequency)).append("\n");
    sb.append("    positioningaccuracy: ").append(toIndentedString(positioningaccuracy)).append("\n");
    sb.append("    synchronicitysupport: ").append(toIndentedString(synchronicitysupport)).append("\n");
    sb.append("    synchronicityaccuracy: ").append(toIndentedString(synchronicityaccuracy)).append("\n");
    sb.append("    nssaasupport: ").append(toIndentedString(nssaasupport)).append("\n");
    sb.append("    n6protection: ").append(toIndentedString(n6protection)).append("\n");
    sb.append("    dnn: ").append(toIndentedString(dnn)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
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

