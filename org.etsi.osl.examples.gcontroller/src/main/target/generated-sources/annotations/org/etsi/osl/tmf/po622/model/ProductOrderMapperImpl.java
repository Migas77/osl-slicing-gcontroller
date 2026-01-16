package org.etsi.osl.tmf.po622.model;

import java.util.LinkedHashSet;
import java.util.List;
import javax.annotation.processing.Generated;
import org.etsi.osl.tmf.common.model.service.Note;
import org.etsi.osl.tmf.prm669.model.RelatedParty;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-28T17:39:05+0000",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.17 (Ubuntu)"
)
public class ProductOrderMapperImpl implements ProductOrderMapper {

    @Override
    public ProductOrder fromProductOrderUpdate(ProductOrderUpdate rpdto) {

        ProductOrder productOrder = new ProductOrder();

        if ( rpdto != null ) {
            if ( rpdto.getCancellationDate() != null ) {
                productOrder.setCancellationDate( rpdto.getCancellationDate() );
            }
            if ( rpdto.getCancellationReason() != null ) {
                productOrder.setCancellationReason( rpdto.getCancellationReason() );
            }
            if ( rpdto.getCategory() != null ) {
                productOrder.setCategory( rpdto.getCategory() );
            }
            if ( rpdto.getCompletionDate() != null ) {
                productOrder.setCompletionDate( rpdto.getCompletionDate() );
            }
            if ( rpdto.getDescription() != null ) {
                productOrder.setDescription( rpdto.getDescription() );
            }
            if ( rpdto.getExpectedCompletionDate() != null ) {
                productOrder.setExpectedCompletionDate( rpdto.getExpectedCompletionDate() );
            }
            if ( rpdto.getExternalId() != null ) {
                productOrder.setExternalId( rpdto.getExternalId() );
            }
            if ( rpdto.getNotificationContact() != null ) {
                productOrder.setNotificationContact( rpdto.getNotificationContact() );
            }
            if ( rpdto.getPriority() != null ) {
                productOrder.setPriority( rpdto.getPriority() );
            }
            if ( rpdto.getRequestedCompletionDate() != null ) {
                productOrder.setRequestedCompletionDate( rpdto.getRequestedCompletionDate() );
            }
            if ( rpdto.getRequestedStartDate() != null ) {
                productOrder.setRequestedStartDate( rpdto.getRequestedStartDate() );
            }
            List<AgreementRef> list = rpdto.getAgreement();
            if ( list != null ) {
                productOrder.setAgreement( new LinkedHashSet<AgreementRef>( list ) );
            }
            if ( rpdto.getBillingAccount() != null ) {
                productOrder.setBillingAccount( rpdto.getBillingAccount() );
            }
            List<RelatedChannel> list1 = rpdto.getChannel();
            if ( list1 != null ) {
                productOrder.setChannel( new LinkedHashSet<RelatedChannel>( list1 ) );
            }
            List<Note> list2 = rpdto.getNote();
            if ( list2 != null ) {
                productOrder.setNote( new LinkedHashSet<Note>( list2 ) );
            }
            List<OrderPrice> list3 = rpdto.getOrderTotalPrice();
            if ( list3 != null ) {
                productOrder.setOrderTotalPrice( new LinkedHashSet<OrderPrice>( list3 ) );
            }
            List<PaymentRef> list4 = rpdto.getPayment();
            if ( list4 != null ) {
                productOrder.setPayment( new LinkedHashSet<PaymentRef>( list4 ) );
            }
            List<ProductOfferingQualificationRef> list5 = rpdto.getProductOfferingQualification();
            if ( list5 != null ) {
                productOrder.setProductOfferingQualification( new LinkedHashSet<ProductOfferingQualificationRef>( list5 ) );
            }
            List<ProductOrderItem> list6 = rpdto.getProductOrderItem();
            if ( list6 != null ) {
                productOrder.setProductOrderItem( new LinkedHashSet<ProductOrderItem>( list6 ) );
            }
            List<QuoteRef> list7 = rpdto.getQuote();
            if ( list7 != null ) {
                productOrder.setQuote( new LinkedHashSet<QuoteRef>( list7 ) );
            }
            List<RelatedParty> list8 = rpdto.getRelatedParty();
            if ( list8 != null ) {
                productOrder.setRelatedParty( new LinkedHashSet<RelatedParty>( list8 ) );
            }
            if ( rpdto.getState() != null ) {
                productOrder.setState( rpdto.getState() );
            }
            if ( rpdto.getAtBaseType() != null ) {
                productOrder.setAtBaseType( rpdto.getAtBaseType() );
            }
            if ( rpdto.getAtSchemaLocation() != null ) {
                productOrder.setAtSchemaLocation( rpdto.getAtSchemaLocation() );
            }
            if ( rpdto.getAtType() != null ) {
                productOrder.setAtType( rpdto.getAtType() );
            }
        }

        return productOrder;
    }

    @Override
    public ProductOrder updateProductOrder(ProductOrder entity, ProductOrderUpdate updateEntity) {

        if ( updateEntity != null ) {
            if ( updateEntity.getCancellationDate() != null ) {
                entity.setCancellationDate( updateEntity.getCancellationDate() );
            }
            if ( updateEntity.getCancellationReason() != null ) {
                entity.setCancellationReason( updateEntity.getCancellationReason() );
            }
            if ( updateEntity.getCategory() != null ) {
                entity.setCategory( updateEntity.getCategory() );
            }
            if ( updateEntity.getCompletionDate() != null ) {
                entity.setCompletionDate( updateEntity.getCompletionDate() );
            }
            if ( updateEntity.getDescription() != null ) {
                entity.setDescription( updateEntity.getDescription() );
            }
            if ( updateEntity.getExpectedCompletionDate() != null ) {
                entity.setExpectedCompletionDate( updateEntity.getExpectedCompletionDate() );
            }
            if ( updateEntity.getExternalId() != null ) {
                entity.setExternalId( updateEntity.getExternalId() );
            }
            if ( updateEntity.getNotificationContact() != null ) {
                entity.setNotificationContact( updateEntity.getNotificationContact() );
            }
            if ( updateEntity.getPriority() != null ) {
                entity.setPriority( updateEntity.getPriority() );
            }
            if ( updateEntity.getRequestedCompletionDate() != null ) {
                entity.setRequestedCompletionDate( updateEntity.getRequestedCompletionDate() );
            }
            if ( updateEntity.getRequestedStartDate() != null ) {
                entity.setRequestedStartDate( updateEntity.getRequestedStartDate() );
            }
            if ( entity.getAgreement() != null ) {
                List<AgreementRef> list = updateEntity.getAgreement();
                if ( list != null ) {
                    entity.getAgreement().clear();
                    entity.getAgreement().addAll( list );
                }
            }
            else {
                List<AgreementRef> list = updateEntity.getAgreement();
                if ( list != null ) {
                    entity.setAgreement( new LinkedHashSet<AgreementRef>( list ) );
                }
            }
            if ( updateEntity.getBillingAccount() != null ) {
                entity.setBillingAccount( updateEntity.getBillingAccount() );
            }
            if ( entity.getChannel() != null ) {
                List<RelatedChannel> list1 = updateEntity.getChannel();
                if ( list1 != null ) {
                    entity.getChannel().clear();
                    entity.getChannel().addAll( list1 );
                }
            }
            else {
                List<RelatedChannel> list1 = updateEntity.getChannel();
                if ( list1 != null ) {
                    entity.setChannel( new LinkedHashSet<RelatedChannel>( list1 ) );
                }
            }
            if ( entity.getOrderTotalPrice() != null ) {
                List<OrderPrice> list2 = updateEntity.getOrderTotalPrice();
                if ( list2 != null ) {
                    entity.getOrderTotalPrice().clear();
                    entity.getOrderTotalPrice().addAll( list2 );
                }
            }
            else {
                List<OrderPrice> list2 = updateEntity.getOrderTotalPrice();
                if ( list2 != null ) {
                    entity.setOrderTotalPrice( new LinkedHashSet<OrderPrice>( list2 ) );
                }
            }
            if ( entity.getPayment() != null ) {
                List<PaymentRef> list3 = updateEntity.getPayment();
                if ( list3 != null ) {
                    entity.getPayment().clear();
                    entity.getPayment().addAll( list3 );
                }
            }
            else {
                List<PaymentRef> list3 = updateEntity.getPayment();
                if ( list3 != null ) {
                    entity.setPayment( new LinkedHashSet<PaymentRef>( list3 ) );
                }
            }
            if ( entity.getProductOfferingQualification() != null ) {
                List<ProductOfferingQualificationRef> list4 = updateEntity.getProductOfferingQualification();
                if ( list4 != null ) {
                    entity.getProductOfferingQualification().clear();
                    entity.getProductOfferingQualification().addAll( list4 );
                }
            }
            else {
                List<ProductOfferingQualificationRef> list4 = updateEntity.getProductOfferingQualification();
                if ( list4 != null ) {
                    entity.setProductOfferingQualification( new LinkedHashSet<ProductOfferingQualificationRef>( list4 ) );
                }
            }
            if ( entity.getQuote() != null ) {
                List<QuoteRef> list5 = updateEntity.getQuote();
                if ( list5 != null ) {
                    entity.getQuote().clear();
                    entity.getQuote().addAll( list5 );
                }
            }
            else {
                List<QuoteRef> list5 = updateEntity.getQuote();
                if ( list5 != null ) {
                    entity.setQuote( new LinkedHashSet<QuoteRef>( list5 ) );
                }
            }
            if ( updateEntity.getState() != null ) {
                entity.setState( updateEntity.getState() );
            }
            if ( updateEntity.getAtBaseType() != null ) {
                entity.setAtBaseType( updateEntity.getAtBaseType() );
            }
            if ( updateEntity.getAtSchemaLocation() != null ) {
                entity.setAtSchemaLocation( updateEntity.getAtSchemaLocation() );
            }
            if ( updateEntity.getAtType() != null ) {
                entity.setAtType( updateEntity.getAtType() );
            }
        }
        entity.setProductOrderItem( updateProductOrderItem(entity, updateEntity) );
        entity.setNote( updateNote(entity, updateEntity) );
        entity.setRelatedParty( updateRelatedParty(entity, updateEntity) );

        return entity;
    }
}
