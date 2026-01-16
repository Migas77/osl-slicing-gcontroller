package org.etsi.osl.tmf.pm628.model;

import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-28T17:39:04+0000",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.17 (Ubuntu)"
)
public class PartyRefOrPartyRoleRefMapperImpl implements PartyRefOrPartyRoleRefMapper {

    @Override
    public PartyRefOrPartyRoleRef map(PartyRefOrPartyRoleRefFVO source) {

        if (source instanceof PartyRefFVO) {
            return partyRefFVOToPartyRef( (PartyRefFVO) source );
        }
        else if (source instanceof PartyRoleRefFVO) {
            return partyRoleRefFVOToPartyRoleRef( (PartyRoleRefFVO) source );
        }
        else {
            throw new IllegalArgumentException("Not all subclasses are supported for this mapping. Missing for " + source.getClass());
        }
    }

    @Override
    public PartyRefOrPartyRoleRef map(PartyRefOrPartyRoleRefMVO source) {

        if (source instanceof PartyRefMVO) {
            return partyRefMVOToPartyRef( (PartyRefMVO) source );
        }
        else if (source instanceof PartyRoleRefMVO) {
            return partyRoleRefMVOToPartyRoleRef( (PartyRoleRefMVO) source );
        }
        else {
            throw new IllegalArgumentException("Not all subclasses are supported for this mapping. Missing for " + source.getClass());
        }
    }

    protected PartyRef partyRefFVOToPartyRef(PartyRefFVO partyRefFVO) {

        PartyRef partyRef = new PartyRef();

        if ( partyRefFVO != null ) {
            if ( partyRefFVO.getUuid() != null ) {
                partyRef.setUuid( partyRefFVO.getUuid() );
            }
            if ( partyRefFVO.getBaseType() != null ) {
                partyRef.setBaseType( partyRefFVO.getBaseType() );
            }
            if ( partyRefFVO.getHref() != null ) {
                partyRef.setHref( partyRefFVO.getHref() );
            }
            if ( partyRefFVO.getSchemaLocation() != null ) {
                partyRef.setSchemaLocation( partyRefFVO.getSchemaLocation() );
            }
            if ( partyRefFVO.getType() != null ) {
                partyRef.setType( partyRefFVO.getType() );
            }
            if ( partyRefFVO.getName() != null ) {
                partyRef.setName( partyRefFVO.getName() );
            }
            if ( partyRefFVO.getReferredType() != null ) {
                partyRef.setReferredType( partyRefFVO.getReferredType() );
            }
        }

        return partyRef;
    }

    protected PartyRoleRef partyRoleRefFVOToPartyRoleRef(PartyRoleRefFVO partyRoleRefFVO) {

        PartyRoleRef partyRoleRef = new PartyRoleRef();

        if ( partyRoleRefFVO != null ) {
            if ( partyRoleRefFVO.getUuid() != null ) {
                partyRoleRef.setUuid( partyRoleRefFVO.getUuid() );
            }
            if ( partyRoleRefFVO.getBaseType() != null ) {
                partyRoleRef.setBaseType( partyRoleRefFVO.getBaseType() );
            }
            if ( partyRoleRefFVO.getHref() != null ) {
                partyRoleRef.setHref( partyRoleRefFVO.getHref() );
            }
            if ( partyRoleRefFVO.getSchemaLocation() != null ) {
                partyRoleRef.setSchemaLocation( partyRoleRefFVO.getSchemaLocation() );
            }
            if ( partyRoleRefFVO.getType() != null ) {
                partyRoleRef.setType( partyRoleRefFVO.getType() );
            }
            if ( partyRoleRefFVO.getName() != null ) {
                partyRoleRef.setName( partyRoleRefFVO.getName() );
            }
            if ( partyRoleRefFVO.getReferredType() != null ) {
                partyRoleRef.setReferredType( partyRoleRefFVO.getReferredType() );
            }
            if ( partyRoleRefFVO.getPartyId() != null ) {
                partyRoleRef.setPartyId( partyRoleRefFVO.getPartyId() );
            }
            if ( partyRoleRefFVO.getPartyName() != null ) {
                partyRoleRef.setPartyName( partyRoleRefFVO.getPartyName() );
            }
        }

        return partyRoleRef;
    }

    protected PartyRef partyRefMVOToPartyRef(PartyRefMVO partyRefMVO) {

        PartyRef partyRef = new PartyRef();

        if ( partyRefMVO != null ) {
            if ( partyRefMVO.getUuid() != null ) {
                partyRef.setUuid( partyRefMVO.getUuid() );
            }
            if ( partyRefMVO.getBaseType() != null ) {
                partyRef.setBaseType( partyRefMVO.getBaseType() );
            }
            if ( partyRefMVO.getHref() != null ) {
                partyRef.setHref( partyRefMVO.getHref() );
            }
            if ( partyRefMVO.getSchemaLocation() != null ) {
                partyRef.setSchemaLocation( partyRefMVO.getSchemaLocation() );
            }
            if ( partyRefMVO.getType() != null ) {
                partyRef.setType( partyRefMVO.getType() );
            }
            if ( partyRefMVO.getName() != null ) {
                partyRef.setName( partyRefMVO.getName() );
            }
            if ( partyRefMVO.getReferredType() != null ) {
                partyRef.setReferredType( partyRefMVO.getReferredType() );
            }
        }

        return partyRef;
    }

    protected PartyRoleRef partyRoleRefMVOToPartyRoleRef(PartyRoleRefMVO partyRoleRefMVO) {

        PartyRoleRef partyRoleRef = new PartyRoleRef();

        if ( partyRoleRefMVO != null ) {
            if ( partyRoleRefMVO.getUuid() != null ) {
                partyRoleRef.setUuid( partyRoleRefMVO.getUuid() );
            }
            if ( partyRoleRefMVO.getBaseType() != null ) {
                partyRoleRef.setBaseType( partyRoleRefMVO.getBaseType() );
            }
            if ( partyRoleRefMVO.getHref() != null ) {
                partyRoleRef.setHref( partyRoleRefMVO.getHref() );
            }
            if ( partyRoleRefMVO.getSchemaLocation() != null ) {
                partyRoleRef.setSchemaLocation( partyRoleRefMVO.getSchemaLocation() );
            }
            if ( partyRoleRefMVO.getType() != null ) {
                partyRoleRef.setType( partyRoleRefMVO.getType() );
            }
            if ( partyRoleRefMVO.getName() != null ) {
                partyRoleRef.setName( partyRoleRefMVO.getName() );
            }
            if ( partyRoleRefMVO.getReferredType() != null ) {
                partyRoleRef.setReferredType( partyRoleRefMVO.getReferredType() );
            }
            if ( partyRoleRefMVO.getPartyId() != null ) {
                partyRoleRef.setPartyId( partyRoleRefMVO.getPartyId() );
            }
            if ( partyRoleRefMVO.getPartyName() != null ) {
                partyRoleRef.setPartyName( partyRoleRefMVO.getPartyName() );
            }
        }

        return partyRoleRef;
    }
}
