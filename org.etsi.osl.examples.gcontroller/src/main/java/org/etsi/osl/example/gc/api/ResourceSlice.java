package org.etsi.osl.example.gc.api;

import lombok.Data;
import org.etsi.osl.domain.model.DomainModelDefinition;
import org.etsi.osl.domain.model.ITMFRCM634_ModelTransformer;
import org.etsi.osl.domain.model.ITMFRI639_ModelTransformer;
import org.etsi.osl.example.gc.api.config.CatalogClient;
import org.etsi.osl.example.gc.api.models.openapi.*;
import org.etsi.osl.example.gc.api.services.SliceService;
import org.etsi.osl.tmf.common.model.Any;
import org.etsi.osl.tmf.common.model.ELifecycle;
import org.etsi.osl.tmf.common.model.EValueType;
import org.etsi.osl.tmf.rcm634.model.ResourceSpecification;
import org.etsi.osl.tmf.rcm634.model.ResourceSpecificationCharacteristic;
import org.etsi.osl.tmf.rcm634.model.ResourceSpecificationCharacteristicValue;
import org.etsi.osl.tmf.rcm634.model.ResourceSpecificationCreate;
import org.etsi.osl.tmf.ri639.model.*;
import org.openapitools.jackson.nullable.JsonNullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;


@Data
public class ResourceSlice extends DomainModelDefinition
implements ITMFRCM634_ModelTransformer, ITMFRI639_ModelTransformer {


  private static final Logger logger = LoggerFactory.getLogger("org.etsi.osl.example.gc");

  public static final String OSL_RSPEC_TYPE = "LogicalResourceSpecification";
  public static final String RESOURCE_NAME = "ResourceSlice";
  public static final String RESOURCE_DESCRIPTION = "Resource Slice description";

  @Autowired
  static CatalogClient aCatalogClient;

  private static ProductOrder productOrder = new ProductOrder();

  private static String paramX="";

  private static String paramZ="none";

  private static String infoMessage="none";

  private static String healthStatus="NA";


  public ResourceSlice(String version, String category) {
    super("", RESOURCE_NAME, version, RESOURCE_DESCRIPTION, category);
  }


  @Override
  public ResourceSpecificationCreate toRSpecCreate_InitRepo() {

    ResourceSpecificationCreate rsc = new ResourceSpecificationCreate();
    
    rsc.setName( this.name );
    rsc.setVersion( this.version );
    rsc.setDescription( this.description );
    rsc.setType( OSL_RSPEC_TYPE );
    rsc.setCategory( this.category);
    
    rsc.setLifecycleStatus( ELifecycle.ACTIVE.getValue() );

    ResourceSpecificationCharacteristic ci = addResourceSpecificationCharacteristicItemShort("Kind", this.category,  EValueType.TEXT.getValue(), this.category , "", true);    
    rsc.addResourceSpecificationCharacteristicItem(ci);

    ObjectToRSCharacteristicsMapper
      .toNullableResourceCharacteristicsStream(productOrder)
      .forEach(rsc::addResourceSpecificationCharacteristicItem);
    
    
    return rsc;
  }


  @Override
  public DomainModelDefinition fromRSpec(ResourceSpecification rSpec) {
    // TODO Auto-generated method stub
    return null;
  }


  /**
   * @param name
   * @param defaultValue
   * @param valueType
   * @param description
   * @param isConfigurable
   * @return
   */
  public ResourceSpecificationCharacteristic addResourceSpecificationCharacteristicItemShort(
          String name,
          String defaultValue,
          String valueType,
          String description,
          String regex,
          Boolean isConfigurable) {


      ResourceSpecificationCharacteristic ci = new ResourceSpecificationCharacteristic();
      ci
      .name( name )
      .description(description)
      .valueType(valueType);
      if (defaultValue!=null) {
          ResourceSpecificationCharacteristicValue val = new ResourceSpecificationCharacteristicValue();
          val.setValue( new Any( defaultValue, null) );
          val.isDefault(true);
          ci.getResourceSpecCharacteristicValue().add( val );
      }
      ci.configurable( isConfigurable );
      ci.regex(regex);
      return ci;
  }
  
  @Override
  public ResourceCreate toResourceCreate() throws Exception {
    return null;        
    
  }
  
  
  /**
   * example 
   */
  public static ResourceUpdate resourceLogic( SliceService sliceService, ResourceUpdate resourceUpdate,  String resourceid ) {

    // TODO ignore for now
//    for (Characteristic c : resourceUpdate.getResourceCharacteristic()) {
//      if (c.getName().equalsIgnoreCase("paramX")) {
//        paramX = c.getValue().getValue();
//      }
//      if (c.getName().equalsIgnoreCase("paramZ")) {
//        paramZ = c.getValue().getValue();
//      }
//    }


    NetworkSliceCreate slice = new NetworkSliceCreate();
    // Required fields
    slice.setId("test_slice_1");
    slice.setName(JsonNullable.of("test"));
    slice.setAdministrativeState(AdministrativeState.UNLOCKED);
    slice.setOperationalState(OperationalState.ENABLED);
    slice.setCoverageArea(List.of("IT"));
    slice.setSst(1);
    slice.setSd("222222");
    slice.setDnn("test.eu");

    // Optional fields with JsonNullable
    slice.setPrioritylabel(JsonNullable.of(100));
    slice.setReliability(JsonNullable.of(new BigDecimal("99.9")));
    slice.setDllatency(JsonNullable.of(20));
    slice.setUllatency(JsonNullable.of(20));
    slice.setDelaytolerance(JsonNullable.of(DelayTolerance.NOT_SUPPORTED));
    slice.setDldeterministiccomm(JsonNullable.of(DeterministicCommAvailability.NOT_SUPPORTED));
    slice.setUldeterministiccomm(JsonNullable.of(DeterministicCommAvailability.NOT_SUPPORTED));
    slice.setUlguathptperue(JsonNullable.of(new BigDecimal("20000")));
    slice.setUlmaxthptperue(JsonNullable.of(new BigDecimal("50000")));
    slice.setDlguathptperue(JsonNullable.of(new BigDecimal("20000")));
    slice.setDlmaxthptperue(JsonNullable.of(new BigDecimal("50000")));

    // N6 Protection
    N6Protection protection = new N6Protection();
    protection.setType(JsonNullable.of("PCC Rule"));
    protection.setName(JsonNullable.of("rule_any"));
    slice.setN6protection(JsonNullable.of(List.of(protection)));

    ProductOrder productOrder = sliceService.createSlice(slice);
    ObjectToRSCharacteristicsMapper
      .toResourceCharacteristicsStream(productOrder)
      .forEach(tuple3 -> {
        resourceUpdate.addResourceCharacteristicItemShort(tuple3.getT1(), tuple3.getT2(), tuple3.getT3());
      });

    
    infoMessage = "all well " + paramX + ", " + paramZ;
    healthStatus = "Healthy";
    
    resourceUpdate.addResourceCharacteristicItemShort("status.infoMessage", infoMessage ,  EValueType.TEXT.getValue());
    resourceUpdate.addResourceCharacteristicItemShort("status.Health", healthStatus,  EValueType.TEXT.getValue());
    resourceUpdate.addResourceCharacteristicItemShort("status.UUID",UUID.randomUUID().toString(),  EValueType.TEXT.getValue());
    resourceUpdate.setResourceStatus(ResourceStatusType.AVAILABLE);
    return resourceUpdate;
    
  }

}
