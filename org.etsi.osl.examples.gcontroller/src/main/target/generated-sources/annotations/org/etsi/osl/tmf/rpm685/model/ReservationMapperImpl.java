package org.etsi.osl.tmf.rpm685.model;

import java.util.LinkedHashSet;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-28T17:39:05+0000",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.17 (Ubuntu)"
)
public class ReservationMapperImpl implements ReservationMapper {

    @Override
    public Reservation fromReservationDTO(ReservationUpdate resdto) {

        Reservation reservation = new Reservation();

        if ( resdto != null ) {
            if ( resdto.getName() != null ) {
                reservation.setName( resdto.getName() );
            }
            if ( resdto.getDescription() != null ) {
                reservation.setDescription( resdto.getDescription() );
            }
            if ( resdto.getValidFor() != null ) {
                reservation.setValidFor( resdto.getValidFor() );
            }
            if ( resdto.getServiceOrderRef() != null ) {
                reservation.serviceOrderRef( resdto.getServiceOrderRef() );
            }
            if ( resdto.getRequestedPeriodEndDateTime() != null ) {
                reservation.setRequestedPeriodEndDateTime( resdto.getRequestedPeriodEndDateTime() );
            }
            if ( resdto.getRequestedPeriodStartDateTime() != null ) {
                reservation.setRequestedPeriodStartDateTime( resdto.getRequestedPeriodStartDateTime() );
            }
            if ( resdto.getRelatedParty() != null ) {
                reservation.setRelatedParty( resdto.getRelatedParty() );
            }
            if ( resdto.getReservationState() != null ) {
                reservation.setReservationState( resdto.getReservationState() );
            }
            List<ReservationItem> list = resdto.getReservationItem();
            if ( list != null ) {
                reservation.setReservationItem( new LinkedHashSet<ReservationItem>( list ) );
            }
        }

        return reservation;
    }

    @Override
    public Reservation updateReservation(Reservation entity, ReservationUpdate updateEntity) {

        if ( updateEntity != null ) {
            if ( updateEntity.getName() != null ) {
                entity.setName( updateEntity.getName() );
            }
            if ( updateEntity.getDescription() != null ) {
                entity.setDescription( updateEntity.getDescription() );
            }
            if ( updateEntity.getValidFor() != null ) {
                entity.setValidFor( updateEntity.getValidFor() );
            }
            if ( updateEntity.getServiceOrderRef() != null ) {
                entity.serviceOrderRef( updateEntity.getServiceOrderRef() );
            }
            if ( updateEntity.getRequestedPeriodEndDateTime() != null ) {
                entity.setRequestedPeriodEndDateTime( updateEntity.getRequestedPeriodEndDateTime() );
            }
            if ( updateEntity.getRequestedPeriodStartDateTime() != null ) {
                entity.setRequestedPeriodStartDateTime( updateEntity.getRequestedPeriodStartDateTime() );
            }
            if ( updateEntity.getRelatedParty() != null ) {
                entity.setRelatedParty( updateEntity.getRelatedParty() );
            }
            if ( updateEntity.getReservationState() != null ) {
                entity.setReservationState( updateEntity.getReservationState() );
            }
            if ( entity.getReservationItem() != null ) {
                List<ReservationItem> list = updateEntity.getReservationItem();
                if ( list != null ) {
                    entity.getReservationItem().clear();
                    entity.getReservationItem().addAll( list );
                }
            }
            else {
                List<ReservationItem> list = updateEntity.getReservationItem();
                if ( list != null ) {
                    entity.setReservationItem( new LinkedHashSet<ReservationItem>( list ) );
                }
            }
        }

        return entity;
    }
}
