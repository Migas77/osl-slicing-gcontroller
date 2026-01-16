package org.openapitools.configuration;

import org.openapitools.model.AdministrativeState;
import org.openapitools.model.CNThptUnit;
import org.openapitools.model.CustomBoolean;
import org.openapitools.model.DelayTolerance;
import org.openapitools.model.DeterministicCommAvailability;
import org.openapitools.model.EnergyKPI;
import org.openapitools.model.Nssaa;
import org.openapitools.model.OperationalState;
import org.openapitools.model.Positioning;
import org.openapitools.model.Positioningfreq;
import org.openapitools.model.Sharing;
import org.openapitools.model.Sliceuse;
import org.openapitools.model.Synchonicity;
import org.openapitools.model.UEmobilityLevel;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;

/**
 * This class provides Spring Converter beans for the enum models in the OpenAPI specification.
 *
 * By default, Spring only converts primitive types to enums using Enum::valueOf, which can prevent
 * correct conversion if the OpenAPI specification is using an `enumPropertyNaming` other than
 * `original` or the specification has an integer enum.
 */
@Configuration(value = "org.openapitools.configuration.enumConverterConfiguration")
public class EnumConverterConfiguration {

    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.administrativeStateConverter")
    Converter<String, AdministrativeState> administrativeStateConverter() {
        return new Converter<String, AdministrativeState>() {
            @Override
            public AdministrativeState convert(String source) {
                return AdministrativeState.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.cnThptUnitConverter")
    Converter<String, CNThptUnit> cnThptUnitConverter() {
        return new Converter<String, CNThptUnit>() {
            @Override
            public CNThptUnit convert(String source) {
                return CNThptUnit.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.customBooleanConverter")
    Converter<String, CustomBoolean> customBooleanConverter() {
        return new Converter<String, CustomBoolean>() {
            @Override
            public CustomBoolean convert(String source) {
                return CustomBoolean.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.delayToleranceConverter")
    Converter<String, DelayTolerance> delayToleranceConverter() {
        return new Converter<String, DelayTolerance>() {
            @Override
            public DelayTolerance convert(String source) {
                return DelayTolerance.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.deterministicCommAvailabilityConverter")
    Converter<String, DeterministicCommAvailability> deterministicCommAvailabilityConverter() {
        return new Converter<String, DeterministicCommAvailability>() {
            @Override
            public DeterministicCommAvailability convert(String source) {
                return DeterministicCommAvailability.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.energyKPIConverter")
    Converter<String, EnergyKPI> energyKPIConverter() {
        return new Converter<String, EnergyKPI>() {
            @Override
            public EnergyKPI convert(String source) {
                return EnergyKPI.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.nssaaConverter")
    Converter<String, Nssaa> nssaaConverter() {
        return new Converter<String, Nssaa>() {
            @Override
            public Nssaa convert(String source) {
                return Nssaa.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.operationalStateConverter")
    Converter<String, OperationalState> operationalStateConverter() {
        return new Converter<String, OperationalState>() {
            @Override
            public OperationalState convert(String source) {
                return OperationalState.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.positioningConverter")
    Converter<String, Positioning> positioningConverter() {
        return new Converter<String, Positioning>() {
            @Override
            public Positioning convert(String source) {
                return Positioning.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.positioningfreqConverter")
    Converter<String, Positioningfreq> positioningfreqConverter() {
        return new Converter<String, Positioningfreq>() {
            @Override
            public Positioningfreq convert(String source) {
                return Positioningfreq.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.sharingConverter")
    Converter<String, Sharing> sharingConverter() {
        return new Converter<String, Sharing>() {
            @Override
            public Sharing convert(String source) {
                return Sharing.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.sliceuseConverter")
    Converter<String, Sliceuse> sliceuseConverter() {
        return new Converter<String, Sliceuse>() {
            @Override
            public Sliceuse convert(String source) {
                return Sliceuse.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.synchonicityConverter")
    Converter<String, Synchonicity> synchonicityConverter() {
        return new Converter<String, Synchonicity>() {
            @Override
            public Synchonicity convert(String source) {
                return Synchonicity.fromValue(source);
            }
        };
    }
    @Bean(name = "org.openapitools.configuration.EnumConverterConfiguration.uEmobilityLevelConverter")
    Converter<String, UEmobilityLevel> uEmobilityLevelConverter() {
        return new Converter<String, UEmobilityLevel>() {
            @Override
            public UEmobilityLevel convert(String source) {
                return UEmobilityLevel.fromValue(source);
            }
        };
    }

}
