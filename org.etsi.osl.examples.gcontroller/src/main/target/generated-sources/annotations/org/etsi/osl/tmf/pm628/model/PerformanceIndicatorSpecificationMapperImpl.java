package org.etsi.osl.tmf.pm628.model;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-28T17:39:05+0000",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.17 (Ubuntu)"
)
public class PerformanceIndicatorSpecificationMapperImpl implements PerformanceIndicatorSpecificationMapper {

    @Override
    public PerformanceIndicatorSpecification createPerformanceIndicatorSpecification(PerformanceIndicatorSpecificationFVO performanceIndicatorSpecificationFVO) {

        PerformanceIndicatorSpecification performanceIndicatorSpecification = new PerformanceIndicatorSpecification();

        if ( performanceIndicatorSpecificationFVO != null ) {
            if ( performanceIndicatorSpecificationFVO.getUuid() != null ) {
                performanceIndicatorSpecification.setUuid( performanceIndicatorSpecificationFVO.getUuid() );
            }
            if ( performanceIndicatorSpecificationFVO.getBaseType() != null ) {
                performanceIndicatorSpecification.setBaseType( performanceIndicatorSpecificationFVO.getBaseType() );
            }
            if ( performanceIndicatorSpecificationFVO.getHref() != null ) {
                performanceIndicatorSpecification.setHref( performanceIndicatorSpecificationFVO.getHref() );
            }
            if ( performanceIndicatorSpecificationFVO.getSchemaLocation() != null ) {
                performanceIndicatorSpecification.setSchemaLocation( performanceIndicatorSpecificationFVO.getSchemaLocation() );
            }
            if ( performanceIndicatorSpecificationFVO.getType() != null ) {
                performanceIndicatorSpecification.setType( performanceIndicatorSpecificationFVO.getType() );
            }
            if ( performanceIndicatorSpecificationFVO.getName() != null ) {
                performanceIndicatorSpecification.setName( performanceIndicatorSpecificationFVO.getName() );
            }
            if ( performanceIndicatorSpecificationFVO.getDescription() != null ) {
                performanceIndicatorSpecification.setDescription( performanceIndicatorSpecificationFVO.getDescription() );
            }
            if ( performanceIndicatorSpecificationFVO.getPerspective() != null ) {
                performanceIndicatorSpecification.setPerspective( performanceIndicatorSpecificationFVO.getPerspective() );
            }
            if ( performanceIndicatorSpecificationFVO.getIndicatorCategory() != null ) {
                performanceIndicatorSpecification.setIndicatorCategory( performanceIndicatorSpecificationFVO.getIndicatorCategory() );
            }
            if ( performanceIndicatorSpecificationFVO.getIndicatorType() != null ) {
                performanceIndicatorSpecification.setIndicatorType( performanceIndicatorSpecificationFVO.getIndicatorType() );
            }
            if ( performanceIndicatorSpecificationFVO.getDerivationAlgorithm() != null ) {
                performanceIndicatorSpecification.setDerivationAlgorithm( performanceIndicatorSpecificationFVO.getDerivationAlgorithm() );
            }
            if ( performanceIndicatorSpecificationFVO.getDerivationMethod() != null ) {
                performanceIndicatorSpecification.setDerivationMethod( performanceIndicatorSpecificationFVO.getDerivationMethod() );
            }
            if ( performanceIndicatorSpecificationFVO.getValidFor() != null ) {
                performanceIndicatorSpecification.setValidFor( performanceIndicatorSpecificationFVO.getValidFor() );
            }
            if ( performanceIndicatorSpecificationFVO.getCollectionType() != null ) {
                performanceIndicatorSpecification.setCollectionType( performanceIndicatorSpecificationFVO.getCollectionType() );
            }
            if ( performanceIndicatorSpecificationFVO.getIndicatorUnit() != null ) {
                performanceIndicatorSpecification.setIndicatorUnit( performanceIndicatorSpecificationFVO.getIndicatorUnit() );
            }
            List<PerformanceIndicatorSpecRelationship> list = performanceIndicatorSpecRelationshipFVOListToPerformanceIndicatorSpecRelationshipList( performanceIndicatorSpecificationFVO.getPerformanceIndicatorSpecRelationship() );
            if ( list != null ) {
                performanceIndicatorSpecification.setPerformanceIndicatorSpecRelationship( list );
            }
        }

        return performanceIndicatorSpecification;
    }

    @Override
    public PerformanceIndicatorSpecification updatePerformanceIndicatorSpecification(PerformanceIndicatorSpecificationMVO performanceIndicatorSpecificationMVO, PerformanceIndicatorSpecification performanceIndicatorSpecification) {

        if ( performanceIndicatorSpecificationMVO != null ) {
            if ( performanceIndicatorSpecificationMVO.getName() != null ) {
                performanceIndicatorSpecification.setName( performanceIndicatorSpecificationMVO.getName() );
            }
            if ( performanceIndicatorSpecificationMVO.getDescription() != null ) {
                performanceIndicatorSpecification.setDescription( performanceIndicatorSpecificationMVO.getDescription() );
            }
            if ( performanceIndicatorSpecificationMVO.getPerspective() != null ) {
                performanceIndicatorSpecification.setPerspective( performanceIndicatorSpecificationMVO.getPerspective() );
            }
            if ( performanceIndicatorSpecificationMVO.getIndicatorCategory() != null ) {
                performanceIndicatorSpecification.setIndicatorCategory( performanceIndicatorSpecificationMVO.getIndicatorCategory() );
            }
            if ( performanceIndicatorSpecificationMVO.getIndicatorType() != null ) {
                performanceIndicatorSpecification.setIndicatorType( performanceIndicatorSpecificationMVO.getIndicatorType() );
            }
            if ( performanceIndicatorSpecificationMVO.getDerivationAlgorithm() != null ) {
                performanceIndicatorSpecification.setDerivationAlgorithm( performanceIndicatorSpecificationMVO.getDerivationAlgorithm() );
            }
            if ( performanceIndicatorSpecificationMVO.getDerivationMethod() != null ) {
                performanceIndicatorSpecification.setDerivationMethod( performanceIndicatorSpecificationMVO.getDerivationMethod() );
            }
            if ( performanceIndicatorSpecificationMVO.getValidFor() != null ) {
                performanceIndicatorSpecification.setValidFor( performanceIndicatorSpecificationMVO.getValidFor() );
            }
            if ( performanceIndicatorSpecificationMVO.getCollectionType() != null ) {
                performanceIndicatorSpecification.setCollectionType( performanceIndicatorSpecificationMVO.getCollectionType() );
            }
            if ( performanceIndicatorSpecificationMVO.getIndicatorUnit() != null ) {
                performanceIndicatorSpecification.setIndicatorUnit( performanceIndicatorSpecificationMVO.getIndicatorUnit() );
            }
            if ( performanceIndicatorSpecification.getPerformanceIndicatorSpecRelationship() != null ) {
                List<PerformanceIndicatorSpecRelationship> list = performanceIndicatorSpecRelationshipMVOListToPerformanceIndicatorSpecRelationshipList( performanceIndicatorSpecificationMVO.getPerformanceIndicatorSpecRelationship() );
                if ( list != null ) {
                    performanceIndicatorSpecification.getPerformanceIndicatorSpecRelationship().clear();
                    performanceIndicatorSpecification.getPerformanceIndicatorSpecRelationship().addAll( list );
                }
            }
            else {
                List<PerformanceIndicatorSpecRelationship> list = performanceIndicatorSpecRelationshipMVOListToPerformanceIndicatorSpecRelationshipList( performanceIndicatorSpecificationMVO.getPerformanceIndicatorSpecRelationship() );
                if ( list != null ) {
                    performanceIndicatorSpecification.setPerformanceIndicatorSpecRelationship( list );
                }
            }
        }

        return performanceIndicatorSpecification;
    }

    protected PerformanceIndicatorSpecRelationship performanceIndicatorSpecRelationshipFVOToPerformanceIndicatorSpecRelationship(PerformanceIndicatorSpecRelationshipFVO performanceIndicatorSpecRelationshipFVO) {

        PerformanceIndicatorSpecRelationship performanceIndicatorSpecRelationship = new PerformanceIndicatorSpecRelationship();

        if ( performanceIndicatorSpecRelationshipFVO != null ) {
            if ( performanceIndicatorSpecRelationshipFVO.getUuid() != null ) {
                performanceIndicatorSpecRelationship.setUuid( performanceIndicatorSpecRelationshipFVO.getUuid() );
            }
            if ( performanceIndicatorSpecRelationshipFVO.getBaseType() != null ) {
                performanceIndicatorSpecRelationship.setBaseType( performanceIndicatorSpecRelationshipFVO.getBaseType() );
            }
            if ( performanceIndicatorSpecRelationshipFVO.getHref() != null ) {
                performanceIndicatorSpecRelationship.setHref( performanceIndicatorSpecRelationshipFVO.getHref() );
            }
            if ( performanceIndicatorSpecRelationshipFVO.getSchemaLocation() != null ) {
                performanceIndicatorSpecRelationship.setSchemaLocation( performanceIndicatorSpecRelationshipFVO.getSchemaLocation() );
            }
            if ( performanceIndicatorSpecRelationshipFVO.getType() != null ) {
                performanceIndicatorSpecRelationship.setType( performanceIndicatorSpecRelationshipFVO.getType() );
            }
            if ( performanceIndicatorSpecRelationshipFVO.getRelationshipType() != null ) {
                performanceIndicatorSpecRelationship.setRelationshipType( performanceIndicatorSpecRelationshipFVO.getRelationshipType() );
            }
            if ( performanceIndicatorSpecRelationshipFVO.getRole() != null ) {
                performanceIndicatorSpecRelationship.setRole( performanceIndicatorSpecRelationshipFVO.getRole() );
            }
            if ( performanceIndicatorSpecRelationshipFVO.getValidFor() != null ) {
                performanceIndicatorSpecRelationship.setValidFor( performanceIndicatorSpecRelationshipFVO.getValidFor() );
            }
        }

        return performanceIndicatorSpecRelationship;
    }

    protected List<PerformanceIndicatorSpecRelationship> performanceIndicatorSpecRelationshipFVOListToPerformanceIndicatorSpecRelationshipList(List<PerformanceIndicatorSpecRelationshipFVO> list) {
        if ( list == null ) {
            return new ArrayList<PerformanceIndicatorSpecRelationship>();
        }

        List<PerformanceIndicatorSpecRelationship> list1 = new ArrayList<PerformanceIndicatorSpecRelationship>( list.size() );
        for ( PerformanceIndicatorSpecRelationshipFVO performanceIndicatorSpecRelationshipFVO : list ) {
            list1.add( performanceIndicatorSpecRelationshipFVOToPerformanceIndicatorSpecRelationship( performanceIndicatorSpecRelationshipFVO ) );
        }

        return list1;
    }

    protected PerformanceIndicatorSpecRelationship performanceIndicatorSpecRelationshipMVOToPerformanceIndicatorSpecRelationship(PerformanceIndicatorSpecRelationshipMVO performanceIndicatorSpecRelationshipMVO) {

        PerformanceIndicatorSpecRelationship performanceIndicatorSpecRelationship = new PerformanceIndicatorSpecRelationship();

        if ( performanceIndicatorSpecRelationshipMVO != null ) {
            if ( performanceIndicatorSpecRelationshipMVO.getUuid() != null ) {
                performanceIndicatorSpecRelationship.setUuid( performanceIndicatorSpecRelationshipMVO.getUuid() );
            }
            if ( performanceIndicatorSpecRelationshipMVO.getBaseType() != null ) {
                performanceIndicatorSpecRelationship.setBaseType( performanceIndicatorSpecRelationshipMVO.getBaseType() );
            }
            if ( performanceIndicatorSpecRelationshipMVO.getHref() != null ) {
                performanceIndicatorSpecRelationship.setHref( performanceIndicatorSpecRelationshipMVO.getHref() );
            }
            if ( performanceIndicatorSpecRelationshipMVO.getSchemaLocation() != null ) {
                performanceIndicatorSpecRelationship.setSchemaLocation( performanceIndicatorSpecRelationshipMVO.getSchemaLocation() );
            }
            if ( performanceIndicatorSpecRelationshipMVO.getType() != null ) {
                performanceIndicatorSpecRelationship.setType( performanceIndicatorSpecRelationshipMVO.getType() );
            }
            if ( performanceIndicatorSpecRelationshipMVO.getRelationshipType() != null ) {
                performanceIndicatorSpecRelationship.setRelationshipType( performanceIndicatorSpecRelationshipMVO.getRelationshipType() );
            }
            if ( performanceIndicatorSpecRelationshipMVO.getRole() != null ) {
                performanceIndicatorSpecRelationship.setRole( performanceIndicatorSpecRelationshipMVO.getRole() );
            }
            if ( performanceIndicatorSpecRelationshipMVO.getValidFor() != null ) {
                performanceIndicatorSpecRelationship.setValidFor( performanceIndicatorSpecRelationshipMVO.getValidFor() );
            }
        }

        return performanceIndicatorSpecRelationship;
    }

    protected List<PerformanceIndicatorSpecRelationship> performanceIndicatorSpecRelationshipMVOListToPerformanceIndicatorSpecRelationshipList(List<PerformanceIndicatorSpecRelationshipMVO> list) {
        if ( list == null ) {
            return new ArrayList<PerformanceIndicatorSpecRelationship>();
        }

        List<PerformanceIndicatorSpecRelationship> list1 = new ArrayList<PerformanceIndicatorSpecRelationship>( list.size() );
        for ( PerformanceIndicatorSpecRelationshipMVO performanceIndicatorSpecRelationshipMVO : list ) {
            list1.add( performanceIndicatorSpecRelationshipMVOToPerformanceIndicatorSpecRelationship( performanceIndicatorSpecRelationshipMVO ) );
        }

        return list1;
    }
}
