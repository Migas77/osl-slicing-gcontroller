package org.etsi.osl.example.gc.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.Tuple;
import org.etsi.osl.tmf.common.model.Any;
import org.etsi.osl.tmf.common.model.EValueType;
import org.etsi.osl.tmf.rcm634.model.ResourceSpecification;
import org.etsi.osl.tmf.rcm634.model.ResourceSpecificationCharacteristic;
import org.etsi.osl.tmf.rcm634.model.ResourceSpecificationCharacteristicValue;
import org.etsi.osl.tmf.stm653.model.CharacteristicSpecification;
import org.openapitools.jackson.nullable.JsonNullable;
import org.openapitools.jackson.nullable.JsonNullableModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.util.function.Tuple3;
import reactor.util.function.Tuples;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class ObjectToRSCharacteristicsMapper {

  private static final Logger logger = LoggerFactory.getLogger("org.etsi.osl.example.gc");

  private static final ObjectMapper mapper = new ObjectMapper()
    .setSerializationInclusion(JsonInclude.Include.ALWAYS)
    .registerModule(new JsonNullableModule());

  public static <T> Stream<ResourceSpecificationCharacteristic> toNullableResourceCharacteristicsStream(T object) {
    return Arrays.stream(object.getClass().getDeclaredFields())
      .filter(field -> !Modifier.isStatic(field.getModifiers()))
      .map(field -> {
        field.setAccessible(true);
        String name = field.getName();
        String valueAsText = null;
        String valueType = "string";

        Object fieldValue = null;
        try {
          fieldValue = field.get(object);

          if (fieldValue instanceof JsonNullable) {
            JsonNullable<?> nullable = (JsonNullable<?>) fieldValue;

            Object value;
            if (nullable.isPresent()) {
              value = nullable.get();
            } else {
              // Only case I need to handle for now
              // for now it's OK
              value = getDefaultValueForJsonNullableType(field);
              logger.info("value defaulted for field: {} to {}", name, value);
            }

            valueType = getValueTypeFromValue(value);
            logger.info("value != null? {} for field: {}", value != null, name);
            logger.info("value.toString if not null {}", value != null ? value.toString() : "null");
            return addResourceSpecificationCharacteristicItemShort(
              name,
              value != null ? value.toString() : null,
              valueType,
              "Parameter: " + name,
              "",
              true
            );

          }

        } catch (IllegalAccessException e) {
          throw new RuntimeException(e);
        }

        return null;
      });
  }

  public static <T> Stream<Tuple3<String, String, String>> toResourceCharacteristicsStream(T object) {

    JsonNode node = mapper.valueToTree(object);

    return StreamSupport.stream(
      ((Iterable<Map.Entry<String, JsonNode>>) node::fields).spliterator(),
      false
    ).map(entry -> {
      String name = entry.getKey();
      JsonNode value = entry.getValue();

      logger.info("OBJECT TO RS CHARACTERISTICS MAPPER:");
      logger.info("stream name: {}", name);
      logger.info("stream value: {}", value);

//      return addResourceSpecificationCharacteristicItemShort(
//        name,
//        value.isNull() ? null : value.asText(),
//        getValueType(value),
//        "Parameter: " + name,
//        "",
//        true
//      );
      return Tuples.of(
        name,
        value.isNull() ? null : value.asText(),
        getValueType(value)
      );
    });
  }

  private static String getValueType(JsonNode node) {
    if (node.isNull()) return EValueType.TEXT.getValue();
    if (node.isInt() || node.isLong()) return EValueType.INTEGER.getValue();
    if (node.isNumber()) return EValueType.FLOAT.getValue();
    if (node.isBoolean()) return EValueType.BOOLEAN.getValue();
    if (node.isArray()) return EValueType.ARRAY.getValue();
    // TODO lacks addition of new stuff like Set, Map
    return EValueType.TEXT.getValue();
  }

  private static String getValueTypeFromValue(Object value) {
    logger.info("get value type for value: {}", value);
    logger.info("value == null? {}", value == null);
    logger.info("value instanceof Boolean? {}", value instanceof Boolean);
    logger.info("value instanceof Integer? {}", value instanceof Integer);
    logger.info("value instanceof Long? {}", value instanceof Long);
    logger.info("value instanceof Number? {}", value instanceof Number);
    logger.info("value instanceof Set? {}", value instanceof Set);
    logger.info("value instanceof Map? {}", value instanceof Map);
    logger.info("value instanceof List? {}", value instanceof List);


    if (value == null) return EValueType.TEXT.getValue();
    if (value instanceof Boolean) return EValueType.BOOLEAN.getValue();
    if (value instanceof Integer || value instanceof Long) return EValueType.INTEGER.getValue();
    if (value instanceof Number) return EValueType.FLOAT.getValue();
    if (value instanceof Set) return EValueType.SET.getValue();
    if (value instanceof Map) return EValueType.MAP.getValue();
    if (value instanceof List) return EValueType.ARRAY.getValue();
    return EValueType.TEXT.getValue();
  }

  private static Object getDefaultValueForJsonNullableType(Field field){
    Type genericType = field.getGenericType();
    ParameterizedType paramType = (ParameterizedType) genericType;
    Type[] typeArgs = paramType.getActualTypeArguments();

    logger.info("=== DEBUG START for field: {} ===", field.getName());
    logger.info("Field declaring class: {}", field.getDeclaringClass().getName());
    logger.info("Generic Type: {}", genericType);
    logger.info("Generic Type class: {}", genericType.getClass().getName());
    logger.info("Is ParameterizedType? {}", genericType instanceof ParameterizedType);
    logger.info("type args length: {}", typeArgs.length);
    logger.info("actual type: {}", typeArgs.length > 0 ? typeArgs[0] : "N/A");
    logger.info("comparison Map.class: {}", typeArgs.length > 0 ? typeArgs[0].equals(Map.class) : "N/A");

    if (typeArgs.length > 0) {
      Type actualType = typeArgs[0];
      if (actualType.equals(String.class)) return "";
      if (actualType.equals(Integer.class)) return 0;
      if (actualType.equals(Long.class)) return 0L;
      if (actualType.equals(Double.class)) return 0.0;
      if (actualType.equals(Float.class)) return 0.0f;
      if (actualType.equals(Boolean.class)) return false;
      if (actualType.equals(Short.class)) return (short) 0;
      if (actualType.equals(Byte.class)) return (byte) 0;
      if (actualType.equals(Character.class)) return '\u0000';

      if (actualType instanceof ParameterizedType) {
        Type rawType = ((ParameterizedType) actualType).getRawType();
        logger.info("raw type");
        logger.info("raw type: {}", rawType);
        if (rawType.equals(List.class)) return Collections.EMPTY_LIST;
        if (rawType.equals(Set.class)) return Collections.EMPTY_SET;
        if (rawType.equals(Map.class)) return Collections.EMPTY_MAP;
      }


    }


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
  private static ResourceSpecificationCharacteristic addResourceSpecificationCharacteristicItemShort(
    String name,
    String defaultValue,
    String valueType,
    String description,
    String regex,
    Boolean isConfigurable) {

    logger.info("default value: {}", defaultValue);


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
}