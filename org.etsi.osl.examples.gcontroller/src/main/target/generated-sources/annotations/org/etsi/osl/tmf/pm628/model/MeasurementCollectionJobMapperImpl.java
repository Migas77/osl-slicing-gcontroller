package org.etsi.osl.tmf.pm628.model;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.etsi.osl.tmf.common.model.AttachmentRef;
import org.etsi.osl.tmf.common.model.service.Note;
import org.etsi.osl.tmf.pcm620.model.PlaceRef;
import org.etsi.osl.tmf.rcm634.model.ResourceSpecificationRef;
import org.etsi.osl.tmf.ri639.model.FeatureRelationship;
import org.mapstruct.factory.Mappers;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-28T17:39:05+0000",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.17 (Ubuntu)"
)
public class MeasurementCollectionJobMapperImpl implements MeasurementCollectionJobMapper {

    private final PerformanceIndicatorSpecificationRefOrValueMapper performanceIndicatorSpecificationRefOrValueMapper = Mappers.getMapper( PerformanceIndicatorSpecificationRefOrValueMapper.class );
    private final PartyRefOrPartyRoleRefMapper partyRefOrPartyRoleRefMapper = Mappers.getMapper( PartyRefOrPartyRoleRefMapper.class );
    private final ResourceRefOrValueMapper resourceRefOrValueMapper = Mappers.getMapper( ResourceRefOrValueMapper.class );

    @Override
    public MeasurementCollectionJob createMeasurementCollectionJob(MeasurementCollectionJobFVO measurementCollectionJobFVO) {

        MeasurementCollectionJob measurementCollectionJob = new MeasurementCollectionJob();

        if ( measurementCollectionJobFVO != null ) {
            if ( measurementCollectionJobFVO.getUuid() != null ) {
                measurementCollectionJob.setUuid( measurementCollectionJobFVO.getUuid() );
            }
            if ( measurementCollectionJobFVO.getBaseType() != null ) {
                measurementCollectionJob.setBaseType( measurementCollectionJobFVO.getBaseType() );
            }
            if ( measurementCollectionJobFVO.getHref() != null ) {
                measurementCollectionJob.setHref( measurementCollectionJobFVO.getHref() );
            }
            if ( measurementCollectionJobFVO.getSchemaLocation() != null ) {
                measurementCollectionJob.setSchemaLocation( measurementCollectionJobFVO.getSchemaLocation() );
            }
            if ( measurementCollectionJobFVO.getType() != null ) {
                measurementCollectionJob.setType( measurementCollectionJobFVO.getType() );
            }
            if ( measurementCollectionJobFVO.getAdminState() != null ) {
                measurementCollectionJob.adminState( measurementCollectionJobFVO.getAdminState() );
            }
            if ( measurementCollectionJobFVO.getCreationTime() != null ) {
                measurementCollectionJob.creationTime( measurementCollectionJobFVO.getCreationTime() );
            }
            if ( measurementCollectionJobFVO.getExecutionState() != null ) {
                measurementCollectionJob.executionState( measurementCollectionJobFVO.getExecutionState() );
            }
            List<FileTransferData> list = fileTransferDataFVOListToFileTransferDataList( measurementCollectionJobFVO.getFileTransferData() );
            if ( list != null ) {
                measurementCollectionJob.fileTransferData( list );
            }
            List<DataAccessEndpoint> list1 = dataAccessEndpointFVOListToDataAccessEndpointList( measurementCollectionJobFVO.getDataAccessEndpoint() );
            if ( list1 != null ) {
                measurementCollectionJob.dataAccessEndpoint( list1 );
            }
            if ( measurementCollectionJobFVO.getJobId() != null ) {
                measurementCollectionJob.jobId( measurementCollectionJobFVO.getJobId() );
            }
            if ( measurementCollectionJobFVO.getJobPriority() != null ) {
                measurementCollectionJob.jobPriority( measurementCollectionJobFVO.getJobPriority() );
            }
            if ( measurementCollectionJobFVO.getLastModifiedTime() != null ) {
                measurementCollectionJob.lastModifiedTime( measurementCollectionJobFVO.getLastModifiedTime() );
            }
            List<ScheduleDefinition> list2 = scheduleDefinitionFVOListToScheduleDefinitionList( measurementCollectionJobFVO.getScheduleDefinition() );
            if ( list2 != null ) {
                measurementCollectionJob.scheduleDefinition( list2 );
            }
            if ( measurementCollectionJobFVO.getConsumingApplicationId() != null ) {
                measurementCollectionJob.consumingApplicationId( measurementCollectionJobFVO.getConsumingApplicationId() );
            }
            if ( measurementCollectionJobFVO.getProducingApplicationId() != null ) {
                measurementCollectionJob.producingApplicationId( measurementCollectionJobFVO.getProducingApplicationId() );
            }
            if ( measurementCollectionJobFVO.getGranularity() != null ) {
                measurementCollectionJob.granularity( measurementCollectionJobFVO.getGranularity() );
            }
            List<PerformanceIndicatorGroupSpecification> list3 = performanceIndicatorGroupSpecificationFVOListToPerformanceIndicatorGroupSpecificationList( measurementCollectionJobFVO.getPerformanceIndicatorGroupSpecification() );
            if ( list3 != null ) {
                measurementCollectionJob.performanceIndicatorGroupSpecification( list3 );
            }
            List<PerformanceIndicatorSpecificationRefOrValue> list4 = performanceIndicatorSpecificationRefOrValueFVOListToPerformanceIndicatorSpecificationRefOrValueList( measurementCollectionJobFVO.getPerformanceIndicatorSpecification() );
            if ( list4 != null ) {
                measurementCollectionJob.performanceIndicatorSpecification( list4 );
            }
            List<TrackingRecord> list5 = trackingRecordFVOListToTrackingRecordList( measurementCollectionJobFVO.getTrackingRecord() );
            if ( list5 != null ) {
                measurementCollectionJob.trackingRecord( list5 );
            }
            if ( measurementCollectionJobFVO.getMonitoredInstancesCriteria() != null ) {
                measurementCollectionJob.monitoredInstancesCriteria( monitoredInstancesCriteriaFVOToMonitoredInstancesCriteria( measurementCollectionJobFVO.getMonitoredInstancesCriteria() ) );
            }
            if ( measurementCollectionJobFVO.getMonitoredClassCriteria() != null ) {
                measurementCollectionJob.monitoredClassCriteria( monitoredClassCriteriaFVOToMonitoredClassCriteria( measurementCollectionJobFVO.getMonitoredClassCriteria() ) );
            }
            if ( measurementCollectionJobFVO.getOutputFormat() != null ) {
                measurementCollectionJob.setOutputFormat( measurementCollectionJobFVO.getOutputFormat() );
            }
            if ( measurementCollectionJobFVO.getReportingPeriod() != null ) {
                measurementCollectionJob.setReportingPeriod( measurementCollectionJobFVO.getReportingPeriod() );
            }
            if ( measurementCollectionJobFVO.getJobCollectionFilter() != null ) {
                measurementCollectionJob.setJobCollectionFilter( dataFilterMapFVOToDataFilterMap( measurementCollectionJobFVO.getJobCollectionFilter() ) );
            }
            if ( measurementCollectionJobFVO.getSearchTaskFilter() != null ) {
                measurementCollectionJob.setSearchTaskFilter( dataFilterMapFVOToDataFilterMap( measurementCollectionJobFVO.getSearchTaskFilter() ) );
            }
            if ( measurementCollectionJobFVO.getJobOnDemand() != null ) {
                measurementCollectionJob.setJobOnDemand( measurementCollectionJobFVO.getJobOnDemand() );
            }
        }

        return measurementCollectionJob;
    }

    @Override
    public MeasurementCollectionJob updateMeasurementCollectionJob(MeasurementCollectionJobMVO measurementCollectionJobMVO, MeasurementCollectionJob measurementCollectionJob) {

        if ( measurementCollectionJobMVO != null ) {
            if ( measurementCollectionJob.getFileTransferData() != null ) {
                List<FileTransferData> list = fileTransferDataMVOListToFileTransferDataList( measurementCollectionJobMVO.getFileTransferData() );
                if ( list != null ) {
                    measurementCollectionJob.getFileTransferData().clear();
                    measurementCollectionJob.getFileTransferData().addAll( list );
                }
            }
            else {
                List<FileTransferData> list = fileTransferDataMVOListToFileTransferDataList( measurementCollectionJobMVO.getFileTransferData() );
                if ( list != null ) {
                    measurementCollectionJob.fileTransferData( list );
                }
            }
            if ( measurementCollectionJob.getDataAccessEndpoint() != null ) {
                List<DataAccessEndpoint> list1 = dataAccessEndpointMVOListToDataAccessEndpointList( measurementCollectionJobMVO.getDataAccessEndpoint() );
                if ( list1 != null ) {
                    measurementCollectionJob.getDataAccessEndpoint().clear();
                    measurementCollectionJob.getDataAccessEndpoint().addAll( list1 );
                }
            }
            else {
                List<DataAccessEndpoint> list1 = dataAccessEndpointMVOListToDataAccessEndpointList( measurementCollectionJobMVO.getDataAccessEndpoint() );
                if ( list1 != null ) {
                    measurementCollectionJob.dataAccessEndpoint( list1 );
                }
            }
            if ( measurementCollectionJob.getScheduleDefinition() != null ) {
                List<ScheduleDefinition> list2 = scheduleDefinitionMVOListToScheduleDefinitionList( measurementCollectionJobMVO.getScheduleDefinition() );
                if ( list2 != null ) {
                    measurementCollectionJob.getScheduleDefinition().clear();
                    measurementCollectionJob.getScheduleDefinition().addAll( list2 );
                }
            }
            else {
                List<ScheduleDefinition> list2 = scheduleDefinitionMVOListToScheduleDefinitionList( measurementCollectionJobMVO.getScheduleDefinition() );
                if ( list2 != null ) {
                    measurementCollectionJob.scheduleDefinition( list2 );
                }
            }
            if ( measurementCollectionJobMVO.getConsumingApplicationId() != null ) {
                measurementCollectionJob.consumingApplicationId( measurementCollectionJobMVO.getConsumingApplicationId() );
            }
            if ( measurementCollectionJobMVO.getProducingApplicationId() != null ) {
                measurementCollectionJob.producingApplicationId( measurementCollectionJobMVO.getProducingApplicationId() );
            }
            if ( measurementCollectionJobMVO.getGranularity() != null ) {
                measurementCollectionJob.granularity( measurementCollectionJobMVO.getGranularity() );
            }
            if ( measurementCollectionJob.getPerformanceIndicatorGroupSpecification() != null ) {
                List<PerformanceIndicatorGroupSpecification> list3 = performanceIndicatorGroupSpecificationMVOListToPerformanceIndicatorGroupSpecificationList( measurementCollectionJobMVO.getPerformanceIndicatorGroupSpecification() );
                if ( list3 != null ) {
                    measurementCollectionJob.getPerformanceIndicatorGroupSpecification().clear();
                    measurementCollectionJob.getPerformanceIndicatorGroupSpecification().addAll( list3 );
                }
            }
            else {
                List<PerformanceIndicatorGroupSpecification> list3 = performanceIndicatorGroupSpecificationMVOListToPerformanceIndicatorGroupSpecificationList( measurementCollectionJobMVO.getPerformanceIndicatorGroupSpecification() );
                if ( list3 != null ) {
                    measurementCollectionJob.performanceIndicatorGroupSpecification( list3 );
                }
            }
            if ( measurementCollectionJob.getPerformanceIndicatorSpecification() != null ) {
                List<PerformanceIndicatorSpecificationRefOrValue> list4 = performanceIndicatorSpecificationMVOListToPerformanceIndicatorSpecificationList( measurementCollectionJobMVO.getPerformanceIndicatorSpecification() );
                if ( list4 != null ) {
                    measurementCollectionJob.getPerformanceIndicatorSpecification().clear();
                    measurementCollectionJob.getPerformanceIndicatorSpecification().addAll( list4 );
                }
            }
            else {
                List<PerformanceIndicatorSpecificationRefOrValue> list4 = performanceIndicatorSpecificationMVOListToPerformanceIndicatorSpecificationList( measurementCollectionJobMVO.getPerformanceIndicatorSpecification() );
                if ( list4 != null ) {
                    measurementCollectionJob.performanceIndicatorSpecification( list4 );
                }
            }
            if ( measurementCollectionJob.getTrackingRecord() != null ) {
                List<TrackingRecord> list5 = trackingRecordMVOListToTrackingRecordList( measurementCollectionJobMVO.getTrackingRecord() );
                if ( list5 != null ) {
                    measurementCollectionJob.getTrackingRecord().clear();
                    measurementCollectionJob.getTrackingRecord().addAll( list5 );
                }
            }
            else {
                List<TrackingRecord> list5 = trackingRecordMVOListToTrackingRecordList( measurementCollectionJobMVO.getTrackingRecord() );
                if ( list5 != null ) {
                    measurementCollectionJob.trackingRecord( list5 );
                }
            }
            if ( measurementCollectionJobMVO.getOutputFormat() != null ) {
                measurementCollectionJob.setOutputFormat( measurementCollectionJobMVO.getOutputFormat() );
            }
            if ( measurementCollectionJobMVO.getReportingPeriod() != null ) {
                measurementCollectionJob.setReportingPeriod( measurementCollectionJobMVO.getReportingPeriod() );
            }
            if ( measurementCollectionJobMVO.getJobCollectionFilter() != null ) {
                if ( measurementCollectionJob.getJobCollectionFilter() == null ) {
                    measurementCollectionJob.setJobCollectionFilter( new DataFilterMap() );
                }
                dataFilterMapMVOToDataFilterMap( measurementCollectionJobMVO.getJobCollectionFilter(), measurementCollectionJob.getJobCollectionFilter() );
            }
            if ( measurementCollectionJobMVO.getSearchTaskFilter() != null ) {
                if ( measurementCollectionJob.getSearchTaskFilter() == null ) {
                    measurementCollectionJob.setSearchTaskFilter( new DataFilterMap() );
                }
                dataFilterMapMVOToDataFilterMap( measurementCollectionJobMVO.getSearchTaskFilter(), measurementCollectionJob.getSearchTaskFilter() );
            }
            if ( measurementCollectionJobMVO.getJobOnDemand() != null ) {
                measurementCollectionJob.setJobOnDemand( measurementCollectionJobMVO.getJobOnDemand() );
            }
        }
        measurementCollectionJob.executionState( measurementCollectionJobMVO.getExecutionState() );

        return measurementCollectionJob;
    }

    @Override
    public List<DataAccessEndpoint> dataAccessEndpointMVOListToDataAccessEndpointList(List<DataAccessEndpointMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<DataAccessEndpoint> list1 = new ArrayList<DataAccessEndpoint>( list.size() );
        for ( DataAccessEndpointMVO dataAccessEndpointMVO : list ) {
            list1.add( dataAccessEndpointMVOToDataAccessEndpoint( dataAccessEndpointMVO ) );
        }

        return list1;
    }

    @Override
    public List<PerformanceIndicatorGroupSpecification> performanceIndicatorGroupSpecificationMVOListToPerformanceIndicatorGroupSpecificationList(List<PerformanceIndicatorGroupSpecificationMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<PerformanceIndicatorGroupSpecification> list1 = new ArrayList<PerformanceIndicatorGroupSpecification>( list.size() );
        for ( PerformanceIndicatorGroupSpecificationMVO performanceIndicatorGroupSpecificationMVO : list ) {
            list1.add( performanceIndicatorGroupSpecificationMVOToPerformanceIndicatorGroupSpecification( performanceIndicatorGroupSpecificationMVO ) );
        }

        return list1;
    }

    @Override
    public List<PerformanceIndicatorSpecificationRefOrValue> performanceIndicatorSpecificationMVOListToPerformanceIndicatorSpecificationList(List<PerformanceIndicatorSpecificationRefOrValueMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<PerformanceIndicatorSpecificationRefOrValue> list1 = new ArrayList<PerformanceIndicatorSpecificationRefOrValue>( list.size() );
        for ( PerformanceIndicatorSpecificationRefOrValueMVO performanceIndicatorSpecificationRefOrValueMVO : list ) {
            list1.add( performanceIndicatorSpecificationRefOrValueMapper.map( performanceIndicatorSpecificationRefOrValueMVO ) );
        }

        return list1;
    }

    @Override
    public List<TrackingRecord> trackingRecordMVOListToTrackingRecordList(List<TrackingRecordMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<TrackingRecord> list1 = new ArrayList<TrackingRecord>( list.size() );
        for ( TrackingRecordMVO trackingRecordMVO : list ) {
            list1.add( trackingRecordMVOToTrackingRecord( trackingRecordMVO ) );
        }

        return list1;
    }

    @Override
    public List<FileTransferData> fileTransferDataMVOListToFileTransferDataList(List<FileTransferDataMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<FileTransferData> list1 = new ArrayList<FileTransferData>( list.size() );
        for ( FileTransferDataMVO fileTransferDataMVO : list ) {
            list1.add( fileTransferDataMVOToFileTransferData( fileTransferDataMVO ) );
        }

        return list1;
    }

    @Override
    public List<ScheduleDefinition> scheduleDefinitionMVOListToScheduleDefinitionList(List<ScheduleDefinitionMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<ScheduleDefinition> list1 = new ArrayList<ScheduleDefinition>( list.size() );
        for ( ScheduleDefinitionMVO scheduleDefinitionMVO : list ) {
            list1.add( scheduleDefinitionMVOToScheduleDefinition( scheduleDefinitionMVO ) );
        }

        return list1;
    }

    protected FileTransferData fileTransferDataFVOToFileTransferData(FileTransferDataFVO fileTransferDataFVO) {

        FileTransferData fileTransferData = new FileTransferData();

        if ( fileTransferDataFVO != null ) {
            if ( fileTransferDataFVO.getTransportProtocol() != null ) {
                fileTransferData.transportProtocol( fileTransferDataFVO.getTransportProtocol() );
            }
            if ( fileTransferDataFVO.getType() != null ) {
                fileTransferData.setType( fileTransferDataFVO.getType() );
            }
            if ( fileTransferDataFVO.getBaseType() != null ) {
                fileTransferData.setBaseType( fileTransferDataFVO.getBaseType() );
            }
            if ( fileTransferDataFVO.getSchemaLocation() != null ) {
                fileTransferData.setSchemaLocation( fileTransferDataFVO.getSchemaLocation() );
            }
            if ( fileTransferDataFVO.getFileLocation() != null ) {
                fileTransferData.setFileLocation( fileTransferDataFVO.getFileLocation() );
            }
            if ( fileTransferDataFVO.getFileFormat() != null ) {
                fileTransferData.setFileFormat( fileTransferDataFVO.getFileFormat() );
            }
            if ( fileTransferDataFVO.getCompressionType() != null ) {
                fileTransferData.setCompressionType( fileTransferDataFVO.getCompressionType() );
            }
            if ( fileTransferDataFVO.getRetentionPeriod() != null ) {
                fileTransferData.setRetentionPeriod( fileTransferDataFVO.getRetentionPeriod() );
            }
            if ( fileTransferDataFVO.getPackingType() != null ) {
                fileTransferData.setPackingType( fileTransferDataFVO.getPackingType() );
            }
        }

        return fileTransferData;
    }

    protected List<FileTransferData> fileTransferDataFVOListToFileTransferDataList(List<FileTransferDataFVO> list) {
        if ( list == null ) {
            return new ArrayList<FileTransferData>();
        }

        List<FileTransferData> list1 = new ArrayList<FileTransferData>( list.size() );
        for ( FileTransferDataFVO fileTransferDataFVO : list ) {
            list1.add( fileTransferDataFVOToFileTransferData( fileTransferDataFVO ) );
        }

        return list1;
    }

    protected Note noteFVOToNote(NoteFVO noteFVO) {

        Note note = new Note();

        if ( noteFVO != null ) {
            if ( noteFVO.getBaseType() != null ) {
                note.setBaseType( noteFVO.getBaseType() );
            }
            if ( noteFVO.getType() != null ) {
                note.setType( noteFVO.getType() );
            }
            if ( noteFVO.getAuthor() != null ) {
                note.setAuthor( noteFVO.getAuthor() );
            }
            if ( noteFVO.getDate() != null ) {
                note.setDate( noteFVO.getDate() );
            }
            if ( noteFVO.getText() != null ) {
                note.setText( noteFVO.getText() );
            }
        }

        return note;
    }

    protected List<Note> noteFVOListToNoteList(List<NoteFVO> list) {
        if ( list == null ) {
            return new ArrayList<Note>();
        }

        List<Note> list1 = new ArrayList<Note>( list.size() );
        for ( NoteFVO noteFVO : list ) {
            list1.add( noteFVOToNote( noteFVO ) );
        }

        return list1;
    }

    protected RelatedResourceOrderItem relatedResourceOrderItemFVOToRelatedResourceOrderItem(RelatedResourceOrderItemFVO relatedResourceOrderItemFVO) {

        RelatedResourceOrderItem relatedResourceOrderItem = new RelatedResourceOrderItem();

        if ( relatedResourceOrderItemFVO != null ) {
            if ( relatedResourceOrderItemFVO.getType() != null ) {
                relatedResourceOrderItem.setType( relatedResourceOrderItemFVO.getType() );
            }
            if ( relatedResourceOrderItemFVO.getBaseType() != null ) {
                relatedResourceOrderItem.setBaseType( relatedResourceOrderItemFVO.getBaseType() );
            }
            if ( relatedResourceOrderItemFVO.getSchemaLocation() != null ) {
                relatedResourceOrderItem.setSchemaLocation( relatedResourceOrderItemFVO.getSchemaLocation() );
            }
            if ( relatedResourceOrderItemFVO.getReferredType() != null ) {
                relatedResourceOrderItem.setReferredType( relatedResourceOrderItemFVO.getReferredType() );
            }
            if ( relatedResourceOrderItemFVO.getResourceOrderHref() != null ) {
                relatedResourceOrderItem.setResourceOrderHref( relatedResourceOrderItemFVO.getResourceOrderHref() );
            }
            if ( relatedResourceOrderItemFVO.getResourceOrderId() != null ) {
                relatedResourceOrderItem.setResourceOrderId( relatedResourceOrderItemFVO.getResourceOrderId() );
            }
            if ( relatedResourceOrderItemFVO.getItemAction() != null ) {
                relatedResourceOrderItem.setItemAction( relatedResourceOrderItemFVO.getItemAction() );
            }
            if ( relatedResourceOrderItemFVO.getItemId() != null ) {
                relatedResourceOrderItem.setItemId( relatedResourceOrderItemFVO.getItemId() );
            }
            if ( relatedResourceOrderItemFVO.getRole() != null ) {
                relatedResourceOrderItem.setRole( relatedResourceOrderItemFVO.getRole() );
            }
        }

        return relatedResourceOrderItem;
    }

    protected List<RelatedResourceOrderItem> relatedResourceOrderItemFVOListToRelatedResourceOrderItemList(List<RelatedResourceOrderItemFVO> list) {
        if ( list == null ) {
            return new ArrayList<RelatedResourceOrderItem>();
        }

        List<RelatedResourceOrderItem> list1 = new ArrayList<RelatedResourceOrderItem>( list.size() );
        for ( RelatedResourceOrderItemFVO relatedResourceOrderItemFVO : list ) {
            list1.add( relatedResourceOrderItemFVOToRelatedResourceOrderItem( relatedResourceOrderItemFVO ) );
        }

        return list1;
    }

    protected PlaceRef placeRefFVOToPlaceRef(PlaceRefFVO placeRefFVO) {

        PlaceRef placeRef = new PlaceRef();

        if ( placeRefFVO != null ) {
            if ( placeRefFVO.getUuid() != null ) {
                placeRef.setUuid( placeRefFVO.getUuid() );
            }
            if ( placeRefFVO.getBaseType() != null ) {
                placeRef.setBaseType( placeRefFVO.getBaseType() );
            }
            if ( placeRefFVO.getHref() != null ) {
                placeRef.setHref( placeRefFVO.getHref() );
            }
            if ( placeRefFVO.getSchemaLocation() != null ) {
                placeRef.setSchemaLocation( placeRefFVO.getSchemaLocation() );
            }
            if ( placeRefFVO.getType() != null ) {
                placeRef.setType( placeRefFVO.getType() );
            }
            if ( placeRefFVO.getName() != null ) {
                placeRef.setName( placeRefFVO.getName() );
            }
            if ( placeRefFVO.getReferredType() != null ) {
                placeRef.setReferredType( placeRefFVO.getReferredType() );
            }
        }

        return placeRef;
    }

    protected RelatedPlaceRef relatedPlaceRefFVOToRelatedPlaceRef(RelatedPlaceRefFVO relatedPlaceRefFVO) {

        RelatedPlaceRef relatedPlaceRef = new RelatedPlaceRef();

        if ( relatedPlaceRefFVO != null ) {
            if ( relatedPlaceRefFVO.getType() != null ) {
                relatedPlaceRef.setType( relatedPlaceRefFVO.getType() );
            }
            if ( relatedPlaceRefFVO.getBaseType() != null ) {
                relatedPlaceRef.setBaseType( relatedPlaceRefFVO.getBaseType() );
            }
            if ( relatedPlaceRefFVO.getSchemaLocation() != null ) {
                relatedPlaceRef.setSchemaLocation( relatedPlaceRefFVO.getSchemaLocation() );
            }
            if ( relatedPlaceRefFVO.getRole() != null ) {
                relatedPlaceRef.setRole( relatedPlaceRefFVO.getRole() );
            }
            if ( relatedPlaceRefFVO.getPlace() != null ) {
                relatedPlaceRef.setPlace( placeRefFVOToPlaceRef( relatedPlaceRefFVO.getPlace() ) );
            }
        }

        return relatedPlaceRef;
    }

    protected List<RelatedPlaceRef> relatedPlaceRefFVOListToRelatedPlaceRefList(List<RelatedPlaceRefFVO> list) {
        if ( list == null ) {
            return new ArrayList<RelatedPlaceRef>();
        }

        List<RelatedPlaceRef> list1 = new ArrayList<RelatedPlaceRef>( list.size() );
        for ( RelatedPlaceRefFVO relatedPlaceRefFVO : list ) {
            list1.add( relatedPlaceRefFVOToRelatedPlaceRef( relatedPlaceRefFVO ) );
        }

        return list1;
    }

    protected RelatedPartyRefOrPartyRoleRef relatedPartyRefOrPartyRoleRefFVOToRelatedPartyRefOrPartyRoleRef(RelatedPartyRefOrPartyRoleRefFVO relatedPartyRefOrPartyRoleRefFVO) {

        RelatedPartyRefOrPartyRoleRef relatedPartyRefOrPartyRoleRef = new RelatedPartyRefOrPartyRoleRef();

        if ( relatedPartyRefOrPartyRoleRefFVO != null ) {
            if ( relatedPartyRefOrPartyRoleRefFVO.getType() != null ) {
                relatedPartyRefOrPartyRoleRef.setType( relatedPartyRefOrPartyRoleRefFVO.getType() );
            }
            if ( relatedPartyRefOrPartyRoleRefFVO.getBaseType() != null ) {
                relatedPartyRefOrPartyRoleRef.setBaseType( relatedPartyRefOrPartyRoleRefFVO.getBaseType() );
            }
            if ( relatedPartyRefOrPartyRoleRefFVO.getSchemaLocation() != null ) {
                relatedPartyRefOrPartyRoleRef.setSchemaLocation( relatedPartyRefOrPartyRoleRefFVO.getSchemaLocation() );
            }
            if ( relatedPartyRefOrPartyRoleRefFVO.getRole() != null ) {
                relatedPartyRefOrPartyRoleRef.setRole( relatedPartyRefOrPartyRoleRefFVO.getRole() );
            }
            if ( relatedPartyRefOrPartyRoleRefFVO.getPartyOrPartyRole() != null ) {
                relatedPartyRefOrPartyRoleRef.setPartyOrPartyRole( partyRefOrPartyRoleRefMapper.map( relatedPartyRefOrPartyRoleRefFVO.getPartyOrPartyRole() ) );
            }
        }

        return relatedPartyRefOrPartyRoleRef;
    }

    protected List<RelatedPartyRefOrPartyRoleRef> relatedPartyRefOrPartyRoleRefFVOListToRelatedPartyRefOrPartyRoleRefList(List<RelatedPartyRefOrPartyRoleRefFVO> list) {
        if ( list == null ) {
            return new ArrayList<RelatedPartyRefOrPartyRoleRef>();
        }

        List<RelatedPartyRefOrPartyRoleRef> list1 = new ArrayList<RelatedPartyRefOrPartyRoleRef>( list.size() );
        for ( RelatedPartyRefOrPartyRoleRefFVO relatedPartyRefOrPartyRoleRefFVO : list ) {
            list1.add( relatedPartyRefOrPartyRoleRefFVOToRelatedPartyRefOrPartyRoleRef( relatedPartyRefOrPartyRoleRefFVO ) );
        }

        return list1;
    }

    protected CharacteristicRelationship characteristicRelationshipFVOToCharacteristicRelationship(CharacteristicRelationshipFVO characteristicRelationshipFVO) {

        CharacteristicRelationship characteristicRelationship = new CharacteristicRelationship();

        if ( characteristicRelationshipFVO != null ) {
            if ( characteristicRelationshipFVO.getUuid() != null ) {
                characteristicRelationship.setUuid( characteristicRelationshipFVO.getUuid() );
            }
            if ( characteristicRelationshipFVO.getBaseType() != null ) {
                characteristicRelationship.setBaseType( characteristicRelationshipFVO.getBaseType() );
            }
            if ( characteristicRelationshipFVO.getSchemaLocation() != null ) {
                characteristicRelationship.setSchemaLocation( characteristicRelationshipFVO.getSchemaLocation() );
            }
            if ( characteristicRelationshipFVO.getType() != null ) {
                characteristicRelationship.type( characteristicRelationshipFVO.getType() );
            }
            if ( characteristicRelationshipFVO.getRelationshipType() != null ) {
                characteristicRelationship.setRelationshipType( characteristicRelationshipFVO.getRelationshipType() );
            }
        }

        return characteristicRelationship;
    }

    protected List<CharacteristicRelationship> characteristicRelationshipFVOListToCharacteristicRelationshipList(List<CharacteristicRelationshipFVO> list) {
        if ( list == null ) {
            return new ArrayList<CharacteristicRelationship>();
        }

        List<CharacteristicRelationship> list1 = new ArrayList<CharacteristicRelationship>( list.size() );
        for ( CharacteristicRelationshipFVO characteristicRelationshipFVO : list ) {
            list1.add( characteristicRelationshipFVOToCharacteristicRelationship( characteristicRelationshipFVO ) );
        }

        return list1;
    }

    protected Characteristic characteristicFVOToCharacteristic(CharacteristicFVO characteristicFVO) {

        Characteristic characteristic = new Characteristic();

        if ( characteristicFVO != null ) {
            if ( characteristicFVO.getBaseType() != null ) {
                characteristic.setBaseType( characteristicFVO.getBaseType() );
            }
            if ( characteristicFVO.getSchemaLocation() != null ) {
                characteristic.setSchemaLocation( characteristicFVO.getSchemaLocation() );
            }
            if ( characteristicFVO.getType() != null ) {
                characteristic.setType( characteristicFVO.getType() );
            }
            if ( characteristicFVO.getName() != null ) {
                characteristic.setName( characteristicFVO.getName() );
            }
            if ( characteristicFVO.getValueType() != null ) {
                characteristic.setValueType( characteristicFVO.getValueType() );
            }
            List<CharacteristicRelationship> list = characteristicRelationshipFVOListToCharacteristicRelationshipList( characteristicFVO.getCharacteristicRelationship() );
            if ( list != null ) {
                characteristic.setCharacteristicRelationship( list );
            }
        }

        return characteristic;
    }

    protected List<Characteristic> characteristicFVOListToCharacteristicList(List<CharacteristicFVO> list) {
        if ( list == null ) {
            return new ArrayList<Characteristic>();
        }

        List<Characteristic> list1 = new ArrayList<Characteristic>( list.size() );
        for ( CharacteristicFVO characteristicFVO : list ) {
            list1.add( characteristicFVOToCharacteristic( characteristicFVO ) );
        }

        return list1;
    }

    protected ResourceRelationship resourceRelationshipFVOToResourceRelationship(ResourceRelationshipFVO resourceRelationshipFVO) {

        ResourceRelationship resourceRelationship = new ResourceRelationship();

        if ( resourceRelationshipFVO != null ) {
            if ( resourceRelationshipFVO.getType() != null ) {
                resourceRelationship.setType( resourceRelationshipFVO.getType() );
            }
            if ( resourceRelationshipFVO.getBaseType() != null ) {
                resourceRelationship.setBaseType( resourceRelationshipFVO.getBaseType() );
            }
            if ( resourceRelationshipFVO.getSchemaLocation() != null ) {
                resourceRelationship.setSchemaLocation( resourceRelationshipFVO.getSchemaLocation() );
            }
            List<Characteristic> list = characteristicFVOListToCharacteristicList( resourceRelationshipFVO.getResourceRelationshipCharacteristic() );
            if ( list != null ) {
                resourceRelationship.setResourceRelationshipCharacteristic( list );
            }
            if ( resourceRelationshipFVO.getResource() != null ) {
                resourceRelationship.setResource( resourceRefOrValueMapper.map( resourceRelationshipFVO.getResource() ) );
            }
            if ( resourceRelationshipFVO.getRelationshipType() != null ) {
                resourceRelationship.setRelationshipType( resourceRelationshipFVO.getRelationshipType() );
            }
        }

        return resourceRelationship;
    }

    protected List<ResourceRelationship> resourceRelationshipFVOListToResourceRelationshipList(List<ResourceRelationshipFVO> list) {
        if ( list == null ) {
            return new ArrayList<ResourceRelationship>();
        }

        List<ResourceRelationship> list1 = new ArrayList<ResourceRelationship>( list.size() );
        for ( ResourceRelationshipFVO resourceRelationshipFVO : list ) {
            list1.add( resourceRelationshipFVOToResourceRelationship( resourceRelationshipFVO ) );
        }

        return list1;
    }

    protected AttachmentRef attachmentRefFVOToAttachmentRef(AttachmentRefFVO attachmentRefFVO) {

        AttachmentRef attachmentRef = new AttachmentRef();

        if ( attachmentRefFVO != null ) {
            if ( attachmentRefFVO.getBaseType() != null ) {
                attachmentRef.setBaseType( attachmentRefFVO.getBaseType() );
            }
            if ( attachmentRefFVO.getHref() != null ) {
                attachmentRef.setHref( attachmentRefFVO.getHref() );
            }
            if ( attachmentRefFVO.getSchemaLocation() != null ) {
                attachmentRef.setSchemaLocation( attachmentRefFVO.getSchemaLocation() );
            }
            if ( attachmentRefFVO.getName() != null ) {
                attachmentRef.setName( attachmentRefFVO.getName() );
            }
            if ( attachmentRefFVO.getDescription() != null ) {
                attachmentRef.setDescription( attachmentRefFVO.getDescription() );
            }
            if ( attachmentRefFVO.getUrl() != null ) {
                attachmentRef.setUrl( attachmentRefFVO.getUrl() );
            }
            if ( attachmentRefFVO.getReferredType() != null ) {
                attachmentRef.setReferredType( attachmentRefFVO.getReferredType() );
            }
            if ( attachmentRefFVO.getId() != null ) {
                attachmentRef.setId( attachmentRefFVO.getId() );
            }
        }

        return attachmentRef;
    }

    protected List<AttachmentRef> attachmentRefFVOListToAttachmentRefList(List<AttachmentRefFVO> list) {
        if ( list == null ) {
            return new ArrayList<AttachmentRef>();
        }

        List<AttachmentRef> list1 = new ArrayList<AttachmentRef>( list.size() );
        for ( AttachmentRefFVO attachmentRefFVO : list ) {
            list1.add( attachmentRefFVOToAttachmentRef( attachmentRefFVO ) );
        }

        return list1;
    }

    protected ResourceSpecificationRef resourceSpecificationRefFVOToResourceSpecificationRef(ResourceSpecificationRefFVO resourceSpecificationRefFVO) {

        ResourceSpecificationRef resourceSpecificationRef = new ResourceSpecificationRef();

        if ( resourceSpecificationRefFVO != null ) {
            if ( resourceSpecificationRefFVO.getBaseType() != null ) {
                resourceSpecificationRef.setBaseType( resourceSpecificationRefFVO.getBaseType() );
            }
            if ( resourceSpecificationRefFVO.getHref() != null ) {
                resourceSpecificationRef.setHref( resourceSpecificationRefFVO.getHref() );
            }
            if ( resourceSpecificationRefFVO.getSchemaLocation() != null ) {
                resourceSpecificationRef.setSchemaLocation( resourceSpecificationRefFVO.getSchemaLocation() );
            }
            if ( resourceSpecificationRefFVO.getType() != null ) {
                resourceSpecificationRef.setType( resourceSpecificationRefFVO.getType() );
            }
            if ( resourceSpecificationRefFVO.getName() != null ) {
                resourceSpecificationRef.setName( resourceSpecificationRefFVO.getName() );
            }
            if ( resourceSpecificationRefFVO.getId() != null ) {
                resourceSpecificationRef.id( resourceSpecificationRefFVO.getId() );
            }
            if ( resourceSpecificationRefFVO.getVersion() != null ) {
                resourceSpecificationRef.setVersion( resourceSpecificationRefFVO.getVersion() );
            }
            if ( resourceSpecificationRefFVO.getReferredType() != null ) {
                resourceSpecificationRef.setReferredType( resourceSpecificationRefFVO.getReferredType() );
            }
        }

        return resourceSpecificationRef;
    }

    protected FeatureRelationship featureRelationshipFVOToFeatureRelationship(FeatureRelationshipFVO featureRelationshipFVO) {

        FeatureRelationship featureRelationship = new FeatureRelationship();

        if ( featureRelationshipFVO != null ) {
            if ( featureRelationshipFVO.getBaseType() != null ) {
                featureRelationship.setBaseType( featureRelationshipFVO.getBaseType() );
            }
            if ( featureRelationshipFVO.getHref() != null ) {
                featureRelationship.setHref( featureRelationshipFVO.getHref() );
            }
            if ( featureRelationshipFVO.getType() != null ) {
                featureRelationship.setType( featureRelationshipFVO.getType() );
            }
            if ( featureRelationshipFVO.getName() != null ) {
                featureRelationship.setName( featureRelationshipFVO.getName() );
            }
            if ( featureRelationshipFVO.getId() != null ) {
                featureRelationship.setId( featureRelationshipFVO.getId() );
            }
            if ( featureRelationshipFVO.getRelationshipType() != null ) {
                featureRelationship.setRelationshipType( featureRelationshipFVO.getRelationshipType().name() );
            }
            if ( featureRelationshipFVO.getValidFor() != null ) {
                featureRelationship.setValidFor( featureRelationshipFVO.getValidFor() );
            }
        }

        return featureRelationship;
    }

    protected List<FeatureRelationship> featureRelationshipFVOListToFeatureRelationshipList(List<FeatureRelationshipFVO> list) {
        if ( list == null ) {
            return new ArrayList<FeatureRelationship>();
        }

        List<FeatureRelationship> list1 = new ArrayList<FeatureRelationship>( list.size() );
        for ( FeatureRelationshipFVO featureRelationshipFVO : list ) {
            list1.add( featureRelationshipFVOToFeatureRelationship( featureRelationshipFVO ) );
        }

        return list1;
    }

    protected PolicyRef policyRefFVOToPolicyRef(PolicyRefFVO policyRefFVO) {

        PolicyRef policyRef = new PolicyRef();

        if ( policyRefFVO != null ) {
            if ( policyRefFVO.getUuid() != null ) {
                policyRef.setUuid( policyRefFVO.getUuid() );
            }
            if ( policyRefFVO.getBaseType() != null ) {
                policyRef.setBaseType( policyRefFVO.getBaseType() );
            }
            if ( policyRefFVO.getHref() != null ) {
                policyRef.setHref( policyRefFVO.getHref() );
            }
            if ( policyRefFVO.getSchemaLocation() != null ) {
                policyRef.setSchemaLocation( policyRefFVO.getSchemaLocation() );
            }
            if ( policyRefFVO.getType() != null ) {
                policyRef.setType( policyRefFVO.getType() );
            }
            if ( policyRefFVO.getName() != null ) {
                policyRef.setName( policyRefFVO.getName() );
            }
            if ( policyRefFVO.getReferredType() != null ) {
                policyRef.setReferredType( policyRefFVO.getReferredType() );
            }
            if ( policyRefFVO.getVersion() != null ) {
                policyRef.setVersion( policyRefFVO.getVersion() );
            }
        }

        return policyRef;
    }

    protected List<PolicyRef> policyRefFVOListToPolicyRefList(List<PolicyRefFVO> list) {
        if ( list == null ) {
            return new ArrayList<PolicyRef>();
        }

        List<PolicyRef> list1 = new ArrayList<PolicyRef>( list.size() );
        for ( PolicyRefFVO policyRefFVO : list ) {
            list1.add( policyRefFVOToPolicyRef( policyRefFVO ) );
        }

        return list1;
    }

    protected Feature featureFVOToFeature(FeatureFVO featureFVO) {

        Feature feature = new Feature();

        if ( featureFVO != null ) {
            if ( featureFVO.getBaseType() != null ) {
                feature.setBaseType( featureFVO.getBaseType() );
            }
            if ( featureFVO.getSchemaLocation() != null ) {
                feature.setSchemaLocation( featureFVO.getSchemaLocation() );
            }
            if ( featureFVO.getType() != null ) {
                feature.setType( featureFVO.getType() );
            }
            if ( featureFVO.getName() != null ) {
                feature.setName( featureFVO.getName() );
            }
            if ( featureFVO.getIsBundle() != null ) {
                feature.setIsBundle( featureFVO.getIsBundle() );
            }
            List<FeatureRelationship> list = featureRelationshipFVOListToFeatureRelationshipList( featureFVO.getFeatureRelationship() );
            if ( list != null ) {
                feature.setFeatureRelationship( list );
            }
            List<Characteristic> list1 = characteristicFVOListToCharacteristicList( featureFVO.getFeatureCharacteristic() );
            if ( list1 != null ) {
                feature.setFeatureCharacteristic( list1 );
            }
            List<PolicyRef> list2 = policyRefFVOListToPolicyRefList( featureFVO.getPolicyConstraint() );
            if ( list2 != null ) {
                feature.setPolicyConstraint( list2 );
            }
            if ( featureFVO.getIsEnabled() != null ) {
                feature.setIsEnabled( featureFVO.getIsEnabled() );
            }
        }

        return feature;
    }

    protected List<Feature> featureFVOListToFeatureList(List<FeatureFVO> list) {
        if ( list == null ) {
            return new ArrayList<Feature>();
        }

        List<Feature> list1 = new ArrayList<Feature>( list.size() );
        for ( FeatureFVO featureFVO : list ) {
            list1.add( featureFVOToFeature( featureFVO ) );
        }

        return list1;
    }

    protected IntentRef intentRefFVOToIntentRef(IntentRefFVO intentRefFVO) {

        IntentRef intentRef = new IntentRef();

        if ( intentRefFVO != null ) {
            if ( intentRefFVO.getType() != null ) {
                intentRef.setType( intentRefFVO.getType() );
            }
            if ( intentRefFVO.getBaseType() != null ) {
                intentRef.setBaseType( intentRefFVO.getBaseType() );
            }
            if ( intentRefFVO.getSchemaLocation() != null ) {
                intentRef.setSchemaLocation( intentRefFVO.getSchemaLocation() );
            }
            if ( intentRefFVO.getHref() != null ) {
                intentRef.setHref( intentRefFVO.getHref() );
            }
            if ( intentRefFVO.getId() != null ) {
                intentRef.setId( intentRefFVO.getId() );
            }
            if ( intentRefFVO.getName() != null ) {
                intentRef.setName( intentRefFVO.getName() );
            }
            if ( intentRefFVO.getReferredType() != null ) {
                intentRef.setReferredType( intentRefFVO.getReferredType() );
            }
        }

        return intentRef;
    }

    protected ExternalIdentifier externalIdentifierFVOToExternalIdentifier(ExternalIdentifierFVO externalIdentifierFVO) {

        ExternalIdentifier externalIdentifier = new ExternalIdentifier();

        if ( externalIdentifierFVO != null ) {
            if ( externalIdentifierFVO.getType() != null ) {
                externalIdentifier.setType( externalIdentifierFVO.getType() );
            }
            if ( externalIdentifierFVO.getBaseType() != null ) {
                externalIdentifier.setBaseType( externalIdentifierFVO.getBaseType() );
            }
            if ( externalIdentifierFVO.getSchemaLocation() != null ) {
                externalIdentifier.setSchemaLocation( externalIdentifierFVO.getSchemaLocation() );
            }
            if ( externalIdentifierFVO.getOwner() != null ) {
                externalIdentifier.setOwner( externalIdentifierFVO.getOwner() );
            }
            if ( externalIdentifierFVO.getExternalIdentifierType() != null ) {
                externalIdentifier.setExternalIdentifierType( externalIdentifierFVO.getExternalIdentifierType() );
            }
        }

        return externalIdentifier;
    }

    protected List<ExternalIdentifier> externalIdentifierFVOListToExternalIdentifierList(List<ExternalIdentifierFVO> list) {
        if ( list == null ) {
            return new ArrayList<ExternalIdentifier>();
        }

        List<ExternalIdentifier> list1 = new ArrayList<ExternalIdentifier>( list.size() );
        for ( ExternalIdentifierFVO externalIdentifierFVO : list ) {
            list1.add( externalIdentifierFVOToExternalIdentifier( externalIdentifierFVO ) );
        }

        return list1;
    }

    protected DataFilterTemplate dataFilterTemplateFVOToDataFilterTemplate(DataFilterTemplateFVO dataFilterTemplateFVO) {

        DataFilterTemplate dataFilterTemplate = new DataFilterTemplate();

        if ( dataFilterTemplateFVO != null ) {
            if ( dataFilterTemplateFVO.getType() != null ) {
                dataFilterTemplate.setType( dataFilterTemplateFVO.getType() );
            }
            if ( dataFilterTemplateFVO.getBaseType() != null ) {
                dataFilterTemplate.setBaseType( dataFilterTemplateFVO.getBaseType() );
            }
            if ( dataFilterTemplateFVO.getSchemaLocation() != null ) {
                dataFilterTemplate.setSchemaLocation( dataFilterTemplateFVO.getSchemaLocation() );
            }
            if ( dataFilterTemplateFVO.getHref() != null ) {
                dataFilterTemplate.setHref( dataFilterTemplateFVO.getHref() );
            }
            if ( dataFilterTemplateFVO.getName() != null ) {
                dataFilterTemplate.setName( dataFilterTemplateFVO.getName() );
            }
            if ( dataFilterTemplateFVO.getDescription() != null ) {
                dataFilterTemplate.setDescription( dataFilterTemplateFVO.getDescription() );
            }
        }

        return dataFilterTemplate;
    }

    protected DataFilterMapItem dataFilterMapItemFVOToDataFilterMapItem(DataFilterMapItemFVO dataFilterMapItemFVO) {

        DataFilterMapItem dataFilterMapItem = new DataFilterMapItem();

        if ( dataFilterMapItemFVO != null ) {
            if ( dataFilterMapItemFVO.getFilterTemplate() != null ) {
                dataFilterMapItem.setFilterTemplate( dataFilterTemplateFVOToDataFilterTemplate( dataFilterMapItemFVO.getFilterTemplate() ) );
            }
            if ( dataFilterMapItemFVO.getStringArray() != null ) {
                dataFilterMapItem.setStringArray( dataFilterMapItemFVO.getStringArray() );
            }
        }

        return dataFilterMapItem;
    }

    protected List<DataFilterMapItem> dataFilterMapItemFVOListToDataFilterMapItemList(List<DataFilterMapItemFVO> list) {
        if ( list == null ) {
            return new ArrayList<DataFilterMapItem>();
        }

        List<DataFilterMapItem> list1 = new ArrayList<DataFilterMapItem>( list.size() );
        for ( DataFilterMapItemFVO dataFilterMapItemFVO : list ) {
            list1.add( dataFilterMapItemFVOToDataFilterMapItem( dataFilterMapItemFVO ) );
        }

        return list1;
    }

    protected DataFilterMap dataFilterMapFVOToDataFilterMap(DataFilterMapFVO dataFilterMapFVO) {

        DataFilterMap dataFilterMap = new DataFilterMap();

        if ( dataFilterMapFVO != null ) {
            if ( dataFilterMapFVO.getType() != null ) {
                dataFilterMap.setType( dataFilterMapFVO.getType() );
            }
            if ( dataFilterMapFVO.getBaseType() != null ) {
                dataFilterMap.setBaseType( dataFilterMapFVO.getBaseType() );
            }
            if ( dataFilterMapFVO.getSchemaLocation() != null ) {
                dataFilterMap.setSchemaLocation( dataFilterMapFVO.getSchemaLocation() );
            }
            List<DataFilterMapItem> list = dataFilterMapItemFVOListToDataFilterMapItemList( dataFilterMapFVO.getMappings() );
            if ( list != null ) {
                dataFilterMap.setMappings( list );
            }
        }

        return dataFilterMap;
    }

    protected DataAccessEndpoint dataAccessEndpointFVOToDataAccessEndpoint(DataAccessEndpointFVO dataAccessEndpointFVO) {

        DataAccessEndpoint dataAccessEndpoint = new DataAccessEndpoint();

        if ( dataAccessEndpointFVO != null ) {
            if ( dataAccessEndpointFVO.getUuid() != null ) {
                dataAccessEndpoint.setUuid( dataAccessEndpointFVO.getUuid() );
            }
            if ( dataAccessEndpointFVO.getBaseType() != null ) {
                dataAccessEndpoint.setBaseType( dataAccessEndpointFVO.getBaseType() );
            }
            if ( dataAccessEndpointFVO.getHref() != null ) {
                dataAccessEndpoint.setHref( dataAccessEndpointFVO.getHref() );
            }
            if ( dataAccessEndpointFVO.getSchemaLocation() != null ) {
                dataAccessEndpoint.setSchemaLocation( dataAccessEndpointFVO.getSchemaLocation() );
            }
            if ( dataAccessEndpointFVO.getType() != null ) {
                dataAccessEndpoint.setType( dataAccessEndpointFVO.getType() );
            }
            if ( dataAccessEndpointFVO.getName() != null ) {
                dataAccessEndpoint.name( dataAccessEndpointFVO.getName() );
            }
            if ( dataAccessEndpointFVO.getCategory() != null ) {
                dataAccessEndpoint.category( dataAccessEndpointFVO.getCategory() );
            }
            if ( dataAccessEndpointFVO.getDescription() != null ) {
                dataAccessEndpoint.description( dataAccessEndpointFVO.getDescription() );
            }
            if ( dataAccessEndpointFVO.getEndOperatingDate() != null ) {
                dataAccessEndpoint.endOperatingDate( dataAccessEndpointFVO.getEndOperatingDate() );
            }
            if ( dataAccessEndpointFVO.getAdministrativeState() != null ) {
                dataAccessEndpoint.administrativeState( dataAccessEndpointFVO.getAdministrativeState() );
            }
            if ( dataAccessEndpointFVO.getOperationalState() != null ) {
                dataAccessEndpoint.operationalState( dataAccessEndpointFVO.getOperationalState() );
            }
            if ( dataAccessEndpointFVO.getResourceStatus() != null ) {
                dataAccessEndpoint.resourceStatus( dataAccessEndpointFVO.getResourceStatus() );
            }
            if ( dataAccessEndpointFVO.getUsageState() != null ) {
                dataAccessEndpoint.usageState( dataAccessEndpointFVO.getUsageState() );
            }
            if ( dataAccessEndpointFVO.getValidFor() != null ) {
                dataAccessEndpoint.validFor( dataAccessEndpointFVO.getValidFor() );
            }
            List<Note> list = noteFVOListToNoteList( dataAccessEndpointFVO.getNote() );
            if ( list != null ) {
                dataAccessEndpoint.note( list );
            }
            List<RelatedResourceOrderItem> list1 = relatedResourceOrderItemFVOListToRelatedResourceOrderItemList( dataAccessEndpointFVO.getResourceOrderItem() );
            if ( list1 != null ) {
                dataAccessEndpoint.resourceOrderItem( list1 );
            }
            List<RelatedPlaceRef> list2 = relatedPlaceRefFVOListToRelatedPlaceRefList( dataAccessEndpointFVO.getPlace() );
            if ( list2 != null ) {
                dataAccessEndpoint.place( list2 );
            }
            List<RelatedPartyRefOrPartyRoleRef> list3 = relatedPartyRefOrPartyRoleRefFVOListToRelatedPartyRefOrPartyRoleRefList( dataAccessEndpointFVO.getRelatedParty() );
            if ( list3 != null ) {
                dataAccessEndpoint.relatedParty( list3 );
            }
            List<ResourceRelationship> list4 = resourceRelationshipFVOListToResourceRelationshipList( dataAccessEndpointFVO.getResourceRelationship() );
            if ( list4 != null ) {
                dataAccessEndpoint.resourceRelationship( list4 );
            }
            List<Characteristic> list5 = characteristicFVOListToCharacteristicList( dataAccessEndpointFVO.getResourceCharacteristic() );
            if ( list5 != null ) {
                dataAccessEndpoint.resourceCharacteristic( list5 );
            }
            List<AttachmentRef> list6 = attachmentRefFVOListToAttachmentRefList( dataAccessEndpointFVO.getAttachment() );
            if ( list6 != null ) {
                dataAccessEndpoint.attachment( list6 );
            }
            if ( dataAccessEndpointFVO.getResourceSpecification() != null ) {
                dataAccessEndpoint.resourceSpecification( resourceSpecificationRefFVOToResourceSpecificationRef( dataAccessEndpointFVO.getResourceSpecification() ) );
            }
            if ( dataAccessEndpointFVO.getStartOperatingDate() != null ) {
                dataAccessEndpoint.startOperatingDate( dataAccessEndpointFVO.getStartOperatingDate() );
            }
            if ( dataAccessEndpointFVO.getResourceVersion() != null ) {
                dataAccessEndpoint.resourceVersion( dataAccessEndpointFVO.getResourceVersion() );
            }
            List<Feature> list7 = featureFVOListToFeatureList( dataAccessEndpointFVO.getActivationFeature() );
            if ( list7 != null ) {
                dataAccessEndpoint.activationFeature( list7 );
            }
            if ( dataAccessEndpointFVO.getIntent() != null ) {
                dataAccessEndpoint.intent( intentRefFVOToIntentRef( dataAccessEndpointFVO.getIntent() ) );
            }
            List<ExternalIdentifier> list8 = externalIdentifierFVOListToExternalIdentifierList( dataAccessEndpointFVO.getExternalIdentifier() );
            if ( list8 != null ) {
                dataAccessEndpoint.externalIdentifier( list8 );
            }
            if ( dataAccessEndpointFVO.getValue() != null ) {
                dataAccessEndpoint.value( dataAccessEndpointFVO.getValue() );
            }
            if ( dataAccessEndpointFVO.getUri() != null ) {
                dataAccessEndpoint.setUri( dataAccessEndpointFVO.getUri() );
            }
            if ( dataAccessEndpointFVO.getUriQueryFilter() != null ) {
                dataAccessEndpoint.setUriQueryFilter( dataFilterMapFVOToDataFilterMap( dataAccessEndpointFVO.getUriQueryFilter() ) );
            }
            if ( dataAccessEndpointFVO.getApiType() != null ) {
                dataAccessEndpoint.setApiType( dataAccessEndpointFVO.getApiType() );
            }
        }

        return dataAccessEndpoint;
    }

    protected List<DataAccessEndpoint> dataAccessEndpointFVOListToDataAccessEndpointList(List<DataAccessEndpointFVO> list) {
        if ( list == null ) {
            return new ArrayList<DataAccessEndpoint>();
        }

        List<DataAccessEndpoint> list1 = new ArrayList<DataAccessEndpoint>( list.size() );
        for ( DataAccessEndpointFVO dataAccessEndpointFVO : list ) {
            list1.add( dataAccessEndpointFVOToDataAccessEndpoint( dataAccessEndpointFVO ) );
        }

        return list1;
    }

    protected DayOfWeekRecurrence dayOfWeekRecurrenceFVOToDayOfWeekRecurrence(DayOfWeekRecurrenceFVO dayOfWeekRecurrenceFVO) {

        DayOfWeekRecurrence dayOfWeekRecurrence = new DayOfWeekRecurrence();

        if ( dayOfWeekRecurrenceFVO != null ) {
            if ( dayOfWeekRecurrenceFVO.getType() != null ) {
                dayOfWeekRecurrence.setType( dayOfWeekRecurrenceFVO.getType() );
            }
            if ( dayOfWeekRecurrenceFVO.getBaseType() != null ) {
                dayOfWeekRecurrence.setBaseType( dayOfWeekRecurrenceFVO.getBaseType() );
            }
            if ( dayOfWeekRecurrenceFVO.getSchemaLocation() != null ) {
                dayOfWeekRecurrence.setSchemaLocation( dayOfWeekRecurrenceFVO.getSchemaLocation() );
            }
            if ( dayOfWeekRecurrenceFVO.getDates() != null ) {
                dayOfWeekRecurrence.setDates( dayOfWeekRecurrenceFVO.getDates() );
            }
        }

        return dayOfWeekRecurrence;
    }

    protected List<DayOfWeekRecurrence> dayOfWeekRecurrenceFVOListToDayOfWeekRecurrenceList(List<DayOfWeekRecurrenceFVO> list) {
        if ( list == null ) {
            return new ArrayList<DayOfWeekRecurrence>();
        }

        List<DayOfWeekRecurrence> list1 = new ArrayList<DayOfWeekRecurrence>( list.size() );
        for ( DayOfWeekRecurrenceFVO dayOfWeekRecurrenceFVO : list ) {
            list1.add( dayOfWeekRecurrenceFVOToDayOfWeekRecurrence( dayOfWeekRecurrenceFVO ) );
        }

        return list1;
    }

    protected DayOfMonthRecurrence dayOfMonthRecurrenceFVOToDayOfMonthRecurrence(DayOfMonthRecurrenceFVO dayOfMonthRecurrenceFVO) {

        DayOfMonthRecurrence dayOfMonthRecurrence = new DayOfMonthRecurrence();

        if ( dayOfMonthRecurrenceFVO != null ) {
            if ( dayOfMonthRecurrenceFVO.getType() != null ) {
                dayOfMonthRecurrence.setType( dayOfMonthRecurrenceFVO.getType() );
            }
            if ( dayOfMonthRecurrenceFVO.getBaseType() != null ) {
                dayOfMonthRecurrence.setBaseType( dayOfMonthRecurrenceFVO.getBaseType() );
            }
            if ( dayOfMonthRecurrenceFVO.getSchemaLocation() != null ) {
                dayOfMonthRecurrence.setSchemaLocation( dayOfMonthRecurrenceFVO.getSchemaLocation() );
            }
            if ( dayOfMonthRecurrenceFVO.getDates() != null ) {
                dayOfMonthRecurrence.setDates( dayOfMonthRecurrenceFVO.getDates() );
            }
        }

        return dayOfMonthRecurrence;
    }

    protected List<DayOfMonthRecurrence> dayOfMonthRecurrenceFVOListToDayOfMonthRecurrenceList(List<DayOfMonthRecurrenceFVO> list) {
        if ( list == null ) {
            return new ArrayList<DayOfMonthRecurrence>();
        }

        List<DayOfMonthRecurrence> list1 = new ArrayList<DayOfMonthRecurrence>( list.size() );
        for ( DayOfMonthRecurrenceFVO dayOfMonthRecurrenceFVO : list ) {
            list1.add( dayOfMonthRecurrenceFVOToDayOfMonthRecurrence( dayOfMonthRecurrenceFVO ) );
        }

        return list1;
    }

    protected MonthlyScheduleDayOfWeekDefinition monthlyScheduleDayOfWeekDefinitionFVOToMonthlyScheduleDayOfWeekDefinition(MonthlyScheduleDayOfWeekDefinitionFVO monthlyScheduleDayOfWeekDefinitionFVO) {

        MonthlyScheduleDayOfWeekDefinition monthlyScheduleDayOfWeekDefinition = new MonthlyScheduleDayOfWeekDefinition();

        if ( monthlyScheduleDayOfWeekDefinitionFVO != null ) {
            if ( monthlyScheduleDayOfWeekDefinitionFVO.getType() != null ) {
                monthlyScheduleDayOfWeekDefinition.setType( monthlyScheduleDayOfWeekDefinitionFVO.getType() );
            }
            if ( monthlyScheduleDayOfWeekDefinitionFVO.getBaseType() != null ) {
                monthlyScheduleDayOfWeekDefinition.setBaseType( monthlyScheduleDayOfWeekDefinitionFVO.getBaseType() );
            }
            if ( monthlyScheduleDayOfWeekDefinitionFVO.getSchemaLocation() != null ) {
                monthlyScheduleDayOfWeekDefinition.setSchemaLocation( monthlyScheduleDayOfWeekDefinitionFVO.getSchemaLocation() );
            }
            List<DayOfMonthRecurrence> list = dayOfMonthRecurrenceFVOListToDayOfMonthRecurrenceList( monthlyScheduleDayOfWeekDefinitionFVO.getDayOfMonthRecurrence() );
            if ( list != null ) {
                monthlyScheduleDayOfWeekDefinition.setDayOfMonthRecurrence( list );
            }
            if ( monthlyScheduleDayOfWeekDefinitionFVO.getRecurringDaySequence() != null ) {
                monthlyScheduleDayOfWeekDefinition.setRecurringDaySequence( monthlyScheduleDayOfWeekDefinitionFVO.getRecurringDaySequence() );
            }
        }

        return monthlyScheduleDayOfWeekDefinition;
    }

    protected ScheduleDefinition scheduleDefinitionFVOToScheduleDefinition(ScheduleDefinitionFVO scheduleDefinitionFVO) {

        ScheduleDefinition scheduleDefinition = new ScheduleDefinition();

        if ( scheduleDefinitionFVO != null ) {
            if ( scheduleDefinitionFVO.getBaseType() != null ) {
                scheduleDefinition.setBaseType( scheduleDefinitionFVO.getBaseType() );
            }
            if ( scheduleDefinitionFVO.getSchemaLocation() != null ) {
                scheduleDefinition.setSchemaLocation( scheduleDefinitionFVO.getSchemaLocation() );
            }
            if ( scheduleDefinitionFVO.getType() != null ) {
                scheduleDefinition.setType( scheduleDefinitionFVO.getType() );
            }
            if ( scheduleDefinitionFVO.getScheduleDefinitionStartTime() != null ) {
                scheduleDefinition.setScheduleDefinitionStartTime( scheduleDefinitionFVO.getScheduleDefinitionStartTime() );
            }
            if ( scheduleDefinitionFVO.getScheduleDefinitionEndTime() != null ) {
                scheduleDefinition.setScheduleDefinitionEndTime( scheduleDefinitionFVO.getScheduleDefinitionEndTime() );
            }
            if ( scheduleDefinitionFVO.getRecurringFrequency() != null ) {
                scheduleDefinition.setRecurringFrequency( scheduleDefinitionFVO.getRecurringFrequency() );
            }
            List<OffsetDateTime> list = scheduleDefinitionFVO.getExcludedDate();
            if ( list != null ) {
                scheduleDefinition.setExcludedDate( new ArrayList<OffsetDateTime>( list ) );
            }
            List<String> list1 = scheduleDefinitionFVO.getExcludedDateString();
            if ( list1 != null ) {
                scheduleDefinition.setExcludedDateString( new ArrayList<String>( list1 ) );
            }
            if ( scheduleDefinitionFVO.getScheduleDefinitionHourRange() != null ) {
                scheduleDefinition.setScheduleDefinitionHourRange( scheduleDefinitionFVO.getScheduleDefinitionHourRange() );
            }
            List<DayOfWeekRecurrence> list2 = dayOfWeekRecurrenceFVOListToDayOfWeekRecurrenceList( scheduleDefinitionFVO.getWeeklyScheduledDefinition() );
            if ( list2 != null ) {
                scheduleDefinition.setWeeklyScheduledDefinition( list2 );
            }
            List<OffsetDateTime> list3 = scheduleDefinitionFVO.getMonthlyScheduleDayOfMonthDefinition();
            if ( list3 != null ) {
                scheduleDefinition.setMonthlyScheduleDayOfMonthDefinition( new ArrayList<OffsetDateTime>( list3 ) );
            }
            List<String> list4 = scheduleDefinitionFVO.getMonthlyScheduleDayOfMonthDefinitionString();
            if ( list4 != null ) {
                scheduleDefinition.setMonthlyScheduleDayOfMonthDefinitionString( new ArrayList<String>( list4 ) );
            }
            if ( scheduleDefinitionFVO.getMonthlyScheduleDayOfWeekDefinition() != null ) {
                scheduleDefinition.setMonthlyScheduleDayOfWeekDefinition( monthlyScheduleDayOfWeekDefinitionFVOToMonthlyScheduleDayOfWeekDefinition( scheduleDefinitionFVO.getMonthlyScheduleDayOfWeekDefinition() ) );
            }
            List<OffsetDateTime> list5 = scheduleDefinitionFVO.getDateScheduleDefintion();
            if ( list5 != null ) {
                scheduleDefinition.setDateScheduleDefintion( new ArrayList<OffsetDateTime>( list5 ) );
            }
            List<String> list6 = scheduleDefinitionFVO.getDateScheduleDefintionString();
            if ( list6 != null ) {
                scheduleDefinition.setDateScheduleDefintionString( new ArrayList<String>( list6 ) );
            }
        }

        return scheduleDefinition;
    }

    protected List<ScheduleDefinition> scheduleDefinitionFVOListToScheduleDefinitionList(List<ScheduleDefinitionFVO> list) {
        if ( list == null ) {
            return new ArrayList<ScheduleDefinition>();
        }

        List<ScheduleDefinition> list1 = new ArrayList<ScheduleDefinition>( list.size() );
        for ( ScheduleDefinitionFVO scheduleDefinitionFVO : list ) {
            list1.add( scheduleDefinitionFVOToScheduleDefinition( scheduleDefinitionFVO ) );
        }

        return list1;
    }

    protected List<PerformanceIndicatorSpecificationRefOrValue> performanceIndicatorSpecificationRefOrValueFVOListToPerformanceIndicatorSpecificationRefOrValueList(List<PerformanceIndicatorSpecificationRefOrValueFVO> list) {
        if ( list == null ) {
            return new ArrayList<PerformanceIndicatorSpecificationRefOrValue>();
        }

        List<PerformanceIndicatorSpecificationRefOrValue> list1 = new ArrayList<PerformanceIndicatorSpecificationRefOrValue>( list.size() );
        for ( PerformanceIndicatorSpecificationRefOrValueFVO performanceIndicatorSpecificationRefOrValueFVO : list ) {
            list1.add( performanceIndicatorSpecificationRefOrValueMapper.map( performanceIndicatorSpecificationRefOrValueFVO ) );
        }

        return list1;
    }

    protected PerformanceIndicatorGroupSpecification performanceIndicatorGroupSpecificationFVOToPerformanceIndicatorGroupSpecification(PerformanceIndicatorGroupSpecificationFVO performanceIndicatorGroupSpecificationFVO) {

        PerformanceIndicatorGroupSpecification performanceIndicatorGroupSpecification = new PerformanceIndicatorGroupSpecification();

        if ( performanceIndicatorGroupSpecificationFVO != null ) {
            if ( performanceIndicatorGroupSpecificationFVO.getBaseType() != null ) {
                performanceIndicatorGroupSpecification.setBaseType( performanceIndicatorGroupSpecificationFVO.getBaseType() );
            }
            if ( performanceIndicatorGroupSpecificationFVO.getSchemaLocation() != null ) {
                performanceIndicatorGroupSpecification.setSchemaLocation( performanceIndicatorGroupSpecificationFVO.getSchemaLocation() );
            }
            if ( performanceIndicatorGroupSpecificationFVO.getType() != null ) {
                performanceIndicatorGroupSpecification.setType( performanceIndicatorGroupSpecificationFVO.getType() );
            }
            if ( performanceIndicatorGroupSpecificationFVO.getName() != null ) {
                performanceIndicatorGroupSpecification.setName( performanceIndicatorGroupSpecificationFVO.getName() );
            }
            if ( performanceIndicatorGroupSpecificationFVO.getGroupCategory() != null ) {
                performanceIndicatorGroupSpecification.setGroupCategory( performanceIndicatorGroupSpecificationFVO.getGroupCategory() );
            }
            List<PerformanceIndicatorSpecificationRefOrValue> list = performanceIndicatorSpecificationRefOrValueFVOListToPerformanceIndicatorSpecificationRefOrValueList( performanceIndicatorGroupSpecificationFVO.getPerformanceIndicatorSpecification() );
            if ( list != null ) {
                performanceIndicatorGroupSpecification.setPerformanceIndicatorSpecification( list );
            }
        }

        return performanceIndicatorGroupSpecification;
    }

    protected List<PerformanceIndicatorGroupSpecification> performanceIndicatorGroupSpecificationFVOListToPerformanceIndicatorGroupSpecificationList(List<PerformanceIndicatorGroupSpecificationFVO> list) {
        if ( list == null ) {
            return new ArrayList<PerformanceIndicatorGroupSpecification>();
        }

        List<PerformanceIndicatorGroupSpecification> list1 = new ArrayList<PerformanceIndicatorGroupSpecification>( list.size() );
        for ( PerformanceIndicatorGroupSpecificationFVO performanceIndicatorGroupSpecificationFVO : list ) {
            list1.add( performanceIndicatorGroupSpecificationFVOToPerformanceIndicatorGroupSpecification( performanceIndicatorGroupSpecificationFVO ) );
        }

        return list1;
    }

    protected TrackingRecord trackingRecordFVOToTrackingRecord(TrackingRecordFVO trackingRecordFVO) {

        TrackingRecord trackingRecord = new TrackingRecord();

        if ( trackingRecordFVO != null ) {
            if ( trackingRecordFVO.getBaseType() != null ) {
                trackingRecord.setBaseType( trackingRecordFVO.getBaseType() );
            }
            if ( trackingRecordFVO.getSchemaLocation() != null ) {
                trackingRecord.setSchemaLocation( trackingRecordFVO.getSchemaLocation() );
            }
            if ( trackingRecordFVO.getType() != null ) {
                trackingRecord.setType( trackingRecordFVO.getType() );
            }
            if ( trackingRecordFVO.getDescription() != null ) {
                trackingRecord.setDescription( trackingRecordFVO.getDescription() );
            }
            List<Characteristic> list = characteristicFVOListToCharacteristicList( trackingRecordFVO.getCharacteristic() );
            if ( list != null ) {
                trackingRecord.setCharacteristic( list );
            }
            if ( trackingRecordFVO.getSystemId() != null ) {
                trackingRecord.setSystemId( trackingRecordFVO.getSystemId() );
            }
            if ( trackingRecordFVO.getTime() != null ) {
                trackingRecord.setTime( trackingRecordFVO.getTime() );
            }
            if ( trackingRecordFVO.getUser() != null ) {
                trackingRecord.setUser( trackingRecordFVO.getUser() );
            }
        }

        return trackingRecord;
    }

    protected List<TrackingRecord> trackingRecordFVOListToTrackingRecordList(List<TrackingRecordFVO> list) {
        if ( list == null ) {
            return new ArrayList<TrackingRecord>();
        }

        List<TrackingRecord> list1 = new ArrayList<TrackingRecord>( list.size() );
        for ( TrackingRecordFVO trackingRecordFVO : list ) {
            list1.add( trackingRecordFVOToTrackingRecord( trackingRecordFVO ) );
        }

        return list1;
    }

    protected MonitoredInstancesCriteria monitoredInstancesCriteriaFVOToMonitoredInstancesCriteria(MonitoredInstancesCriteriaFVO monitoredInstancesCriteriaFVO) {

        MonitoredInstancesCriteria monitoredInstancesCriteria = new MonitoredInstancesCriteria();

        if ( monitoredInstancesCriteriaFVO != null ) {
            if ( monitoredInstancesCriteriaFVO.getType() != null ) {
                monitoredInstancesCriteria.setType( monitoredInstancesCriteriaFVO.getType() );
            }
            if ( monitoredInstancesCriteriaFVO.getBaseType() != null ) {
                monitoredInstancesCriteria.setBaseType( monitoredInstancesCriteriaFVO.getBaseType() );
            }
            if ( monitoredInstancesCriteriaFVO.getSchemaLocation() != null ) {
                monitoredInstancesCriteria.setSchemaLocation( monitoredInstancesCriteriaFVO.getSchemaLocation() );
            }
            List<String> list = monitoredInstancesCriteriaFVO.getMonitoredObjectInstances();
            if ( list != null ) {
                monitoredInstancesCriteria.setMonitoredObjectInstances( new ArrayList<String>( list ) );
            }
        }

        return monitoredInstancesCriteria;
    }

    protected MonitoredClassCriteria monitoredClassCriteriaFVOToMonitoredClassCriteria(MonitoredClassCriteriaFVO monitoredClassCriteriaFVO) {

        MonitoredClassCriteria monitoredClassCriteria = new MonitoredClassCriteria();

        if ( monitoredClassCriteriaFVO != null ) {
            if ( monitoredClassCriteriaFVO.getType() != null ) {
                monitoredClassCriteria.setType( monitoredClassCriteriaFVO.getType() );
            }
            if ( monitoredClassCriteriaFVO.getBaseType() != null ) {
                monitoredClassCriteria.setBaseType( monitoredClassCriteriaFVO.getBaseType() );
            }
            if ( monitoredClassCriteriaFVO.getSchemaLocation() != null ) {
                monitoredClassCriteria.setSchemaLocation( monitoredClassCriteriaFVO.getSchemaLocation() );
            }
            if ( monitoredClassCriteriaFVO.getMonitoredObjectClass() != null ) {
                monitoredClassCriteria.setMonitoredObjectClass( monitoredClassCriteriaFVO.getMonitoredObjectClass() );
            }
            if ( monitoredClassCriteriaFVO.getObjectInstanceFilter() != null ) {
                monitoredClassCriteria.setObjectInstanceFilter( monitoredClassCriteriaFVO.getObjectInstanceFilter() );
            }
        }

        return monitoredClassCriteria;
    }

    protected DataFilterTemplate dataFilterTemplateMVOToDataFilterTemplate(DataFilterTemplateMVO dataFilterTemplateMVO) {

        DataFilterTemplate dataFilterTemplate = new DataFilterTemplate();

        if ( dataFilterTemplateMVO != null ) {
            if ( dataFilterTemplateMVO.getType() != null ) {
                dataFilterTemplate.setType( dataFilterTemplateMVO.getType() );
            }
            if ( dataFilterTemplateMVO.getBaseType() != null ) {
                dataFilterTemplate.setBaseType( dataFilterTemplateMVO.getBaseType() );
            }
            if ( dataFilterTemplateMVO.getSchemaLocation() != null ) {
                dataFilterTemplate.setSchemaLocation( dataFilterTemplateMVO.getSchemaLocation() );
            }
            if ( dataFilterTemplateMVO.getId() != null ) {
                dataFilterTemplate.setId( dataFilterTemplateMVO.getId() );
            }
            if ( dataFilterTemplateMVO.getHref() != null ) {
                dataFilterTemplate.setHref( dataFilterTemplateMVO.getHref() );
            }
            if ( dataFilterTemplateMVO.getName() != null ) {
                dataFilterTemplate.setName( dataFilterTemplateMVO.getName() );
            }
            if ( dataFilterTemplateMVO.getDescription() != null ) {
                dataFilterTemplate.setDescription( dataFilterTemplateMVO.getDescription() );
            }
        }

        return dataFilterTemplate;
    }

    protected DataFilterMapItem dataFilterMapItemMVOToDataFilterMapItem(DataFilterMapItemMVO dataFilterMapItemMVO) {

        DataFilterMapItem dataFilterMapItem = new DataFilterMapItem();

        if ( dataFilterMapItemMVO != null ) {
            if ( dataFilterMapItemMVO.getFilterTemplate() != null ) {
                dataFilterMapItem.setFilterTemplate( dataFilterTemplateMVOToDataFilterTemplate( dataFilterMapItemMVO.getFilterTemplate() ) );
            }
            if ( dataFilterMapItemMVO.getStringArray() != null ) {
                dataFilterMapItem.setStringArray( dataFilterMapItemMVO.getStringArray() );
            }
        }

        return dataFilterMapItem;
    }

    protected List<DataFilterMapItem> dataFilterMapItemMVOListToDataFilterMapItemList(List<DataFilterMapItemMVO> list) {
        if ( list == null ) {
            return new ArrayList<DataFilterMapItem>();
        }

        List<DataFilterMapItem> list1 = new ArrayList<DataFilterMapItem>( list.size() );
        for ( DataFilterMapItemMVO dataFilterMapItemMVO : list ) {
            list1.add( dataFilterMapItemMVOToDataFilterMapItem( dataFilterMapItemMVO ) );
        }

        return list1;
    }

    protected void dataFilterMapMVOToDataFilterMap(DataFilterMapMVO dataFilterMapMVO, DataFilterMap mappingTarget) {

        if ( dataFilterMapMVO != null ) {
            if ( dataFilterMapMVO.getType() != null ) {
                mappingTarget.setType( dataFilterMapMVO.getType() );
            }
            else {
                mappingTarget.setType( null );
            }
            if ( dataFilterMapMVO.getBaseType() != null ) {
                mappingTarget.setBaseType( dataFilterMapMVO.getBaseType() );
            }
            else {
                mappingTarget.setBaseType( null );
            }
            if ( dataFilterMapMVO.getSchemaLocation() != null ) {
                mappingTarget.setSchemaLocation( dataFilterMapMVO.getSchemaLocation() );
            }
            else {
                mappingTarget.setSchemaLocation( null );
            }
            if ( mappingTarget.getMappings() != null ) {
                List<DataFilterMapItem> list = dataFilterMapItemMVOListToDataFilterMapItemList( dataFilterMapMVO.getMappings() );
                if ( list != null ) {
                    mappingTarget.getMappings().clear();
                    mappingTarget.getMappings().addAll( list );
                }
            }
            else {
                List<DataFilterMapItem> list = dataFilterMapItemMVOListToDataFilterMapItemList( dataFilterMapMVO.getMappings() );
                if ( list != null ) {
                    mappingTarget.setMappings( list );
                }
            }
        }
    }

    protected Note noteMVOToNote(NoteMVO noteMVO) {

        Note note = new Note();

        if ( noteMVO != null ) {
            if ( noteMVO.getUuid() != null ) {
                note.setUuid( noteMVO.getUuid() );
            }
            if ( noteMVO.getBaseType() != null ) {
                note.setBaseType( noteMVO.getBaseType() );
            }
            if ( noteMVO.getSchemaLocation() != null ) {
                note.setSchemaLocation( noteMVO.getSchemaLocation() );
            }
            if ( noteMVO.getType() != null ) {
                note.setType( noteMVO.getType() );
            }
            if ( noteMVO.getAuthor() != null ) {
                note.setAuthor( noteMVO.getAuthor() );
            }
            if ( noteMVO.getDate() != null ) {
                note.setDate( noteMVO.getDate() );
            }
            if ( noteMVO.getText() != null ) {
                note.setText( noteMVO.getText() );
            }
        }

        return note;
    }

    protected List<Note> noteMVOListToNoteList(List<NoteMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<Note> list1 = new ArrayList<Note>( list.size() );
        for ( NoteMVO noteMVO : list ) {
            list1.add( noteMVOToNote( noteMVO ) );
        }

        return list1;
    }

    protected RelatedResourceOrderItem relatedResourceOrderItemMVOToRelatedResourceOrderItem(RelatedResourceOrderItemMVO relatedResourceOrderItemMVO) {

        RelatedResourceOrderItem relatedResourceOrderItem = new RelatedResourceOrderItem();

        if ( relatedResourceOrderItemMVO != null ) {
            if ( relatedResourceOrderItemMVO.getType() != null ) {
                relatedResourceOrderItem.setType( relatedResourceOrderItemMVO.getType() );
            }
            if ( relatedResourceOrderItemMVO.getBaseType() != null ) {
                relatedResourceOrderItem.setBaseType( relatedResourceOrderItemMVO.getBaseType() );
            }
            if ( relatedResourceOrderItemMVO.getSchemaLocation() != null ) {
                relatedResourceOrderItem.setSchemaLocation( relatedResourceOrderItemMVO.getSchemaLocation() );
            }
            if ( relatedResourceOrderItemMVO.getReferredType() != null ) {
                relatedResourceOrderItem.setReferredType( relatedResourceOrderItemMVO.getReferredType() );
            }
            if ( relatedResourceOrderItemMVO.getResourceOrderHref() != null ) {
                relatedResourceOrderItem.setResourceOrderHref( relatedResourceOrderItemMVO.getResourceOrderHref() );
            }
            if ( relatedResourceOrderItemMVO.getResourceOrderId() != null ) {
                relatedResourceOrderItem.setResourceOrderId( relatedResourceOrderItemMVO.getResourceOrderId() );
            }
            if ( relatedResourceOrderItemMVO.getItemAction() != null ) {
                relatedResourceOrderItem.setItemAction( relatedResourceOrderItemMVO.getItemAction() );
            }
            if ( relatedResourceOrderItemMVO.getItemId() != null ) {
                relatedResourceOrderItem.setItemId( relatedResourceOrderItemMVO.getItemId() );
            }
            if ( relatedResourceOrderItemMVO.getRole() != null ) {
                relatedResourceOrderItem.setRole( relatedResourceOrderItemMVO.getRole() );
            }
        }

        return relatedResourceOrderItem;
    }

    protected List<RelatedResourceOrderItem> relatedResourceOrderItemMVOListToRelatedResourceOrderItemList(List<RelatedResourceOrderItemMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<RelatedResourceOrderItem> list1 = new ArrayList<RelatedResourceOrderItem>( list.size() );
        for ( RelatedResourceOrderItemMVO relatedResourceOrderItemMVO : list ) {
            list1.add( relatedResourceOrderItemMVOToRelatedResourceOrderItem( relatedResourceOrderItemMVO ) );
        }

        return list1;
    }

    protected PlaceRef placeRefMVOToPlaceRef(PlaceRefMVO placeRefMVO) {

        PlaceRef placeRef = new PlaceRef();

        if ( placeRefMVO != null ) {
            if ( placeRefMVO.getUuid() != null ) {
                placeRef.setUuid( placeRefMVO.getUuid() );
            }
            if ( placeRefMVO.getBaseType() != null ) {
                placeRef.setBaseType( placeRefMVO.getBaseType() );
            }
            if ( placeRefMVO.getHref() != null ) {
                placeRef.setHref( placeRefMVO.getHref() );
            }
            if ( placeRefMVO.getSchemaLocation() != null ) {
                placeRef.setSchemaLocation( placeRefMVO.getSchemaLocation() );
            }
            if ( placeRefMVO.getType() != null ) {
                placeRef.setType( placeRefMVO.getType() );
            }
            if ( placeRefMVO.getName() != null ) {
                placeRef.setName( placeRefMVO.getName() );
            }
            if ( placeRefMVO.getReferredType() != null ) {
                placeRef.setReferredType( placeRefMVO.getReferredType() );
            }
        }

        return placeRef;
    }

    protected RelatedPlaceRef relatedPlaceRefMVOToRelatedPlaceRef(RelatedPlaceRefMVO relatedPlaceRefMVO) {

        RelatedPlaceRef relatedPlaceRef = new RelatedPlaceRef();

        if ( relatedPlaceRefMVO != null ) {
            if ( relatedPlaceRefMVO.getType() != null ) {
                relatedPlaceRef.setType( relatedPlaceRefMVO.getType() );
            }
            if ( relatedPlaceRefMVO.getBaseType() != null ) {
                relatedPlaceRef.setBaseType( relatedPlaceRefMVO.getBaseType() );
            }
            if ( relatedPlaceRefMVO.getSchemaLocation() != null ) {
                relatedPlaceRef.setSchemaLocation( relatedPlaceRefMVO.getSchemaLocation() );
            }
            if ( relatedPlaceRefMVO.getRole() != null ) {
                relatedPlaceRef.setRole( relatedPlaceRefMVO.getRole() );
            }
            if ( relatedPlaceRefMVO.getPlace() != null ) {
                relatedPlaceRef.setPlace( placeRefMVOToPlaceRef( relatedPlaceRefMVO.getPlace() ) );
            }
        }

        return relatedPlaceRef;
    }

    protected List<RelatedPlaceRef> relatedPlaceRefMVOListToRelatedPlaceRefList(List<RelatedPlaceRefMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<RelatedPlaceRef> list1 = new ArrayList<RelatedPlaceRef>( list.size() );
        for ( RelatedPlaceRefMVO relatedPlaceRefMVO : list ) {
            list1.add( relatedPlaceRefMVOToRelatedPlaceRef( relatedPlaceRefMVO ) );
        }

        return list1;
    }

    protected RelatedPartyRefOrPartyRoleRef relatedPartyRefOrPartyRoleRefMVOToRelatedPartyRefOrPartyRoleRef(RelatedPartyRefOrPartyRoleRefMVO relatedPartyRefOrPartyRoleRefMVO) {

        RelatedPartyRefOrPartyRoleRef relatedPartyRefOrPartyRoleRef = new RelatedPartyRefOrPartyRoleRef();

        if ( relatedPartyRefOrPartyRoleRefMVO != null ) {
            if ( relatedPartyRefOrPartyRoleRefMVO.getType() != null ) {
                relatedPartyRefOrPartyRoleRef.setType( relatedPartyRefOrPartyRoleRefMVO.getType() );
            }
            if ( relatedPartyRefOrPartyRoleRefMVO.getBaseType() != null ) {
                relatedPartyRefOrPartyRoleRef.setBaseType( relatedPartyRefOrPartyRoleRefMVO.getBaseType() );
            }
            if ( relatedPartyRefOrPartyRoleRefMVO.getSchemaLocation() != null ) {
                relatedPartyRefOrPartyRoleRef.setSchemaLocation( relatedPartyRefOrPartyRoleRefMVO.getSchemaLocation() );
            }
            if ( relatedPartyRefOrPartyRoleRefMVO.getRole() != null ) {
                relatedPartyRefOrPartyRoleRef.setRole( relatedPartyRefOrPartyRoleRefMVO.getRole() );
            }
            if ( relatedPartyRefOrPartyRoleRefMVO.getPartyOrPartyRole() != null ) {
                relatedPartyRefOrPartyRoleRef.setPartyOrPartyRole( partyRefOrPartyRoleRefMapper.map( relatedPartyRefOrPartyRoleRefMVO.getPartyOrPartyRole() ) );
            }
        }

        return relatedPartyRefOrPartyRoleRef;
    }

    protected List<RelatedPartyRefOrPartyRoleRef> relatedPartyRefOrPartyRoleRefMVOListToRelatedPartyRefOrPartyRoleRefList(List<RelatedPartyRefOrPartyRoleRefMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<RelatedPartyRefOrPartyRoleRef> list1 = new ArrayList<RelatedPartyRefOrPartyRoleRef>( list.size() );
        for ( RelatedPartyRefOrPartyRoleRefMVO relatedPartyRefOrPartyRoleRefMVO : list ) {
            list1.add( relatedPartyRefOrPartyRoleRefMVOToRelatedPartyRefOrPartyRoleRef( relatedPartyRefOrPartyRoleRefMVO ) );
        }

        return list1;
    }

    protected CharacteristicRelationship characteristicRelationshipMVOToCharacteristicRelationship(CharacteristicRelationshipMVO characteristicRelationshipMVO) {

        CharacteristicRelationship characteristicRelationship = new CharacteristicRelationship();

        if ( characteristicRelationshipMVO != null ) {
            if ( characteristicRelationshipMVO.getUuid() != null ) {
                characteristicRelationship.setUuid( characteristicRelationshipMVO.getUuid() );
            }
            if ( characteristicRelationshipMVO.getBaseType() != null ) {
                characteristicRelationship.setBaseType( characteristicRelationshipMVO.getBaseType() );
            }
            if ( characteristicRelationshipMVO.getSchemaLocation() != null ) {
                characteristicRelationship.setSchemaLocation( characteristicRelationshipMVO.getSchemaLocation() );
            }
            if ( characteristicRelationshipMVO.getType() != null ) {
                characteristicRelationship.type( characteristicRelationshipMVO.getType() );
            }
            if ( characteristicRelationshipMVO.getRelationshipType() != null ) {
                characteristicRelationship.setRelationshipType( characteristicRelationshipMVO.getRelationshipType() );
            }
        }

        return characteristicRelationship;
    }

    protected List<CharacteristicRelationship> characteristicRelationshipMVOListToCharacteristicRelationshipList(List<CharacteristicRelationshipMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<CharacteristicRelationship> list1 = new ArrayList<CharacteristicRelationship>( list.size() );
        for ( CharacteristicRelationshipMVO characteristicRelationshipMVO : list ) {
            list1.add( characteristicRelationshipMVOToCharacteristicRelationship( characteristicRelationshipMVO ) );
        }

        return list1;
    }

    protected Characteristic characteristicMVOToCharacteristic(CharacteristicMVO characteristicMVO) {

        Characteristic characteristic = new Characteristic();

        if ( characteristicMVO != null ) {
            if ( characteristicMVO.getUuid() != null ) {
                characteristic.setUuid( characteristicMVO.getUuid() );
            }
            if ( characteristicMVO.getBaseType() != null ) {
                characteristic.setBaseType( characteristicMVO.getBaseType() );
            }
            if ( characteristicMVO.getSchemaLocation() != null ) {
                characteristic.setSchemaLocation( characteristicMVO.getSchemaLocation() );
            }
            if ( characteristicMVO.getType() != null ) {
                characteristic.setType( characteristicMVO.getType() );
            }
            if ( characteristicMVO.getName() != null ) {
                characteristic.setName( characteristicMVO.getName() );
            }
            if ( characteristicMVO.getValueType() != null ) {
                characteristic.setValueType( characteristicMVO.getValueType() );
            }
            List<CharacteristicRelationship> list = characteristicRelationshipMVOListToCharacteristicRelationshipList( characteristicMVO.getCharacteristicRelationship() );
            if ( list != null ) {
                characteristic.setCharacteristicRelationship( list );
            }
        }

        return characteristic;
    }

    protected List<Characteristic> characteristicMVOListToCharacteristicList(List<CharacteristicMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<Characteristic> list1 = new ArrayList<Characteristic>( list.size() );
        for ( CharacteristicMVO characteristicMVO : list ) {
            list1.add( characteristicMVOToCharacteristic( characteristicMVO ) );
        }

        return list1;
    }

    protected ResourceRelationship resourceRelationshipMVOToResourceRelationship(ResourceRelationshipMVO resourceRelationshipMVO) {

        ResourceRelationship resourceRelationship = new ResourceRelationship();

        if ( resourceRelationshipMVO != null ) {
            if ( resourceRelationshipMVO.getUuid() != null ) {
                resourceRelationship.setUuid( resourceRelationshipMVO.getUuid() );
            }
            if ( resourceRelationshipMVO.getType() != null ) {
                resourceRelationship.setType( resourceRelationshipMVO.getType() );
            }
            if ( resourceRelationshipMVO.getBaseType() != null ) {
                resourceRelationship.setBaseType( resourceRelationshipMVO.getBaseType() );
            }
            if ( resourceRelationshipMVO.getSchemaLocation() != null ) {
                resourceRelationship.setSchemaLocation( resourceRelationshipMVO.getSchemaLocation() );
            }
            List<Characteristic> list = characteristicMVOListToCharacteristicList( resourceRelationshipMVO.getResourceRelationshipCharacteristic() );
            if ( list != null ) {
                resourceRelationship.setResourceRelationshipCharacteristic( list );
            }
            if ( resourceRelationshipMVO.getResource() != null ) {
                resourceRelationship.setResource( resourceRefOrValueMapper.map( resourceRelationshipMVO.getResource() ) );
            }
            if ( resourceRelationshipMVO.getRelationshipType() != null ) {
                resourceRelationship.setRelationshipType( resourceRelationshipMVO.getRelationshipType() );
            }
        }

        return resourceRelationship;
    }

    protected List<ResourceRelationship> resourceRelationshipMVOListToResourceRelationshipList(List<ResourceRelationshipMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<ResourceRelationship> list1 = new ArrayList<ResourceRelationship>( list.size() );
        for ( ResourceRelationshipMVO resourceRelationshipMVO : list ) {
            list1.add( resourceRelationshipMVOToResourceRelationship( resourceRelationshipMVO ) );
        }

        return list1;
    }

    protected AttachmentRef attachmentRefMVOToAttachmentRef(AttachmentRefMVO attachmentRefMVO) {

        AttachmentRef attachmentRef = new AttachmentRef();

        if ( attachmentRefMVO != null ) {
            if ( attachmentRefMVO.getHref() != null ) {
                attachmentRef.setHref( attachmentRefMVO.getHref() );
            }
            if ( attachmentRefMVO.getSchemaLocation() != null ) {
                attachmentRef.setSchemaLocation( attachmentRefMVO.getSchemaLocation() );
            }
            if ( attachmentRefMVO.getType() != null ) {
                attachmentRef.setType( attachmentRefMVO.getType() );
            }
            if ( attachmentRefMVO.getName() != null ) {
                attachmentRef.setName( attachmentRefMVO.getName() );
            }
            if ( attachmentRefMVO.getDescription() != null ) {
                attachmentRef.setDescription( attachmentRefMVO.getDescription() );
            }
            if ( attachmentRefMVO.getUrl() != null ) {
                attachmentRef.setUrl( attachmentRefMVO.getUrl() );
            }
            if ( attachmentRefMVO.getReferredType() != null ) {
                attachmentRef.setReferredType( attachmentRefMVO.getReferredType() );
            }
            if ( attachmentRefMVO.getId() != null ) {
                attachmentRef.setId( attachmentRefMVO.getId() );
            }
        }

        return attachmentRef;
    }

    protected List<AttachmentRef> attachmentRefMVOListToAttachmentRefList(List<AttachmentRefMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<AttachmentRef> list1 = new ArrayList<AttachmentRef>( list.size() );
        for ( AttachmentRefMVO attachmentRefMVO : list ) {
            list1.add( attachmentRefMVOToAttachmentRef( attachmentRefMVO ) );
        }

        return list1;
    }

    protected ResourceSpecificationRef resourceSpecificationRefMVOToResourceSpecificationRef(ResourceSpecificationRefMVO resourceSpecificationRefMVO) {

        ResourceSpecificationRef resourceSpecificationRef = new ResourceSpecificationRef();

        if ( resourceSpecificationRefMVO != null ) {
            if ( resourceSpecificationRefMVO.getBaseType() != null ) {
                resourceSpecificationRef.setBaseType( resourceSpecificationRefMVO.getBaseType() );
            }
            if ( resourceSpecificationRefMVO.getHref() != null ) {
                resourceSpecificationRef.setHref( resourceSpecificationRefMVO.getHref() );
            }
            if ( resourceSpecificationRefMVO.getSchemaLocation() != null ) {
                resourceSpecificationRef.setSchemaLocation( resourceSpecificationRefMVO.getSchemaLocation() );
            }
            if ( resourceSpecificationRefMVO.getType() != null ) {
                resourceSpecificationRef.setType( resourceSpecificationRefMVO.getType() );
            }
            if ( resourceSpecificationRefMVO.getName() != null ) {
                resourceSpecificationRef.setName( resourceSpecificationRefMVO.getName() );
            }
            if ( resourceSpecificationRefMVO.getId() != null ) {
                resourceSpecificationRef.id( resourceSpecificationRefMVO.getId() );
            }
            if ( resourceSpecificationRefMVO.getVersion() != null ) {
                resourceSpecificationRef.setVersion( resourceSpecificationRefMVO.getVersion() );
            }
            if ( resourceSpecificationRefMVO.getReferredType() != null ) {
                resourceSpecificationRef.setReferredType( resourceSpecificationRefMVO.getReferredType() );
            }
        }

        return resourceSpecificationRef;
    }

    protected FeatureRelationship featureRelationshipMVOToFeatureRelationship(FeatureRelationshipMVO featureRelationshipMVO) {

        FeatureRelationship featureRelationship = new FeatureRelationship();

        if ( featureRelationshipMVO != null ) {
            if ( featureRelationshipMVO.getBaseType() != null ) {
                featureRelationship.setBaseType( featureRelationshipMVO.getBaseType() );
            }
            if ( featureRelationshipMVO.getHref() != null ) {
                featureRelationship.setHref( featureRelationshipMVO.getHref() );
            }
            if ( featureRelationshipMVO.getSchemaLocation() != null ) {
                featureRelationship.setSchemaLocation( featureRelationshipMVO.getSchemaLocation() );
            }
            if ( featureRelationshipMVO.getType() != null ) {
                featureRelationship.setType( featureRelationshipMVO.getType() );
            }
            if ( featureRelationshipMVO.getName() != null ) {
                featureRelationship.setName( featureRelationshipMVO.getName() );
            }
            if ( featureRelationshipMVO.getId() != null ) {
                featureRelationship.setId( featureRelationshipMVO.getId() );
            }
            if ( featureRelationshipMVO.getRelationshipType() != null ) {
                featureRelationship.setRelationshipType( featureRelationshipMVO.getRelationshipType().name() );
            }
            if ( featureRelationshipMVO.getValidFor() != null ) {
                featureRelationship.setValidFor( featureRelationshipMVO.getValidFor() );
            }
        }

        return featureRelationship;
    }

    protected List<FeatureRelationship> featureRelationshipMVOListToFeatureRelationshipList(List<FeatureRelationshipMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<FeatureRelationship> list1 = new ArrayList<FeatureRelationship>( list.size() );
        for ( FeatureRelationshipMVO featureRelationshipMVO : list ) {
            list1.add( featureRelationshipMVOToFeatureRelationship( featureRelationshipMVO ) );
        }

        return list1;
    }

    protected PolicyRef policyRefMVOToPolicyRef(PolicyRefMVO policyRefMVO) {

        PolicyRef policyRef = new PolicyRef();

        if ( policyRefMVO != null ) {
            if ( policyRefMVO.getUuid() != null ) {
                policyRef.setUuid( policyRefMVO.getUuid() );
            }
            if ( policyRefMVO.getBaseType() != null ) {
                policyRef.setBaseType( policyRefMVO.getBaseType() );
            }
            if ( policyRefMVO.getHref() != null ) {
                policyRef.setHref( policyRefMVO.getHref() );
            }
            if ( policyRefMVO.getSchemaLocation() != null ) {
                policyRef.setSchemaLocation( policyRefMVO.getSchemaLocation() );
            }
            if ( policyRefMVO.getType() != null ) {
                policyRef.setType( policyRefMVO.getType() );
            }
            if ( policyRefMVO.getName() != null ) {
                policyRef.setName( policyRefMVO.getName() );
            }
            if ( policyRefMVO.getReferredType() != null ) {
                policyRef.setReferredType( policyRefMVO.getReferredType() );
            }
            if ( policyRefMVO.getVersion() != null ) {
                policyRef.setVersion( policyRefMVO.getVersion() );
            }
        }

        return policyRef;
    }

    protected List<PolicyRef> policyRefMVOListToPolicyRefList(List<PolicyRefMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<PolicyRef> list1 = new ArrayList<PolicyRef>( list.size() );
        for ( PolicyRefMVO policyRefMVO : list ) {
            list1.add( policyRefMVOToPolicyRef( policyRefMVO ) );
        }

        return list1;
    }

    protected Feature featureMVOToFeature(FeatureMVO featureMVO) {

        Feature feature = new Feature();

        if ( featureMVO != null ) {
            if ( featureMVO.getUuid() != null ) {
                feature.setUuid( featureMVO.getUuid() );
            }
            if ( featureMVO.getBaseType() != null ) {
                feature.setBaseType( featureMVO.getBaseType() );
            }
            if ( featureMVO.getSchemaLocation() != null ) {
                feature.setSchemaLocation( featureMVO.getSchemaLocation() );
            }
            if ( featureMVO.getType() != null ) {
                feature.setType( featureMVO.getType() );
            }
            if ( featureMVO.getName() != null ) {
                feature.setName( featureMVO.getName() );
            }
            if ( featureMVO.getIsBundle() != null ) {
                feature.setIsBundle( featureMVO.getIsBundle() );
            }
            List<FeatureRelationship> list = featureRelationshipMVOListToFeatureRelationshipList( featureMVO.getFeatureRelationship() );
            if ( list != null ) {
                feature.setFeatureRelationship( list );
            }
            List<Characteristic> list1 = characteristicMVOListToCharacteristicList( featureMVO.getFeatureCharacteristic() );
            if ( list1 != null ) {
                feature.setFeatureCharacteristic( list1 );
            }
            List<PolicyRef> list2 = policyRefMVOListToPolicyRefList( featureMVO.getPolicyConstraint() );
            if ( list2 != null ) {
                feature.setPolicyConstraint( list2 );
            }
            if ( featureMVO.getIsEnabled() != null ) {
                feature.setIsEnabled( featureMVO.getIsEnabled() );
            }
        }

        return feature;
    }

    protected List<Feature> featureMVOListToFeatureList(List<FeatureMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<Feature> list1 = new ArrayList<Feature>( list.size() );
        for ( FeatureMVO featureMVO : list ) {
            list1.add( featureMVOToFeature( featureMVO ) );
        }

        return list1;
    }

    protected IntentRef intentRefMVOToIntentRef(IntentRefMVO intentRefMVO) {

        IntentRef intentRef = new IntentRef();

        if ( intentRefMVO != null ) {
            if ( intentRefMVO.getType() != null ) {
                intentRef.setType( intentRefMVO.getType() );
            }
            if ( intentRefMVO.getBaseType() != null ) {
                intentRef.setBaseType( intentRefMVO.getBaseType() );
            }
            if ( intentRefMVO.getSchemaLocation() != null ) {
                intentRef.setSchemaLocation( intentRefMVO.getSchemaLocation() );
            }
            if ( intentRefMVO.getHref() != null ) {
                intentRef.setHref( intentRefMVO.getHref() );
            }
            if ( intentRefMVO.getId() != null ) {
                intentRef.setId( intentRefMVO.getId() );
            }
            if ( intentRefMVO.getName() != null ) {
                intentRef.setName( intentRefMVO.getName() );
            }
            if ( intentRefMVO.getReferredType() != null ) {
                intentRef.setReferredType( intentRefMVO.getReferredType() );
            }
        }

        return intentRef;
    }

    protected ExternalIdentifier externalIdentifierMVOToExternalIdentifier(ExternalIdentifierMVO externalIdentifierMVO) {

        ExternalIdentifier externalIdentifier = new ExternalIdentifier();

        if ( externalIdentifierMVO != null ) {
            if ( externalIdentifierMVO.getType() != null ) {
                externalIdentifier.setType( externalIdentifierMVO.getType() );
            }
            if ( externalIdentifierMVO.getBaseType() != null ) {
                externalIdentifier.setBaseType( externalIdentifierMVO.getBaseType() );
            }
            if ( externalIdentifierMVO.getSchemaLocation() != null ) {
                externalIdentifier.setSchemaLocation( externalIdentifierMVO.getSchemaLocation() );
            }
            if ( externalIdentifierMVO.getOwner() != null ) {
                externalIdentifier.setOwner( externalIdentifierMVO.getOwner() );
            }
            if ( externalIdentifierMVO.getExternalIdentifierType() != null ) {
                externalIdentifier.setExternalIdentifierType( externalIdentifierMVO.getExternalIdentifierType() );
            }
            if ( externalIdentifierMVO.getId() != null ) {
                externalIdentifier.setId( externalIdentifierMVO.getId() );
            }
        }

        return externalIdentifier;
    }

    protected List<ExternalIdentifier> externalIdentifierMVOListToExternalIdentifierList(List<ExternalIdentifierMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<ExternalIdentifier> list1 = new ArrayList<ExternalIdentifier>( list.size() );
        for ( ExternalIdentifierMVO externalIdentifierMVO : list ) {
            list1.add( externalIdentifierMVOToExternalIdentifier( externalIdentifierMVO ) );
        }

        return list1;
    }

    protected List<DataFilterMapItem> dataFilterMapItemMVOListToDataFilterMapItemList1(List<DataFilterMapItemMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<DataFilterMapItem> list1 = new ArrayList<DataFilterMapItem>( list.size() );
        for ( DataFilterMapItemMVO dataFilterMapItemMVO : list ) {
            list1.add( dataFilterMapItemMVOToDataFilterMapItem( dataFilterMapItemMVO ) );
        }

        return list1;
    }

    protected DataFilterMap dataFilterMapMVOToDataFilterMap1(DataFilterMapMVO dataFilterMapMVO) {

        DataFilterMap dataFilterMap = new DataFilterMap();

        if ( dataFilterMapMVO != null ) {
            if ( dataFilterMapMVO.getType() != null ) {
                dataFilterMap.setType( dataFilterMapMVO.getType() );
            }
            if ( dataFilterMapMVO.getBaseType() != null ) {
                dataFilterMap.setBaseType( dataFilterMapMVO.getBaseType() );
            }
            if ( dataFilterMapMVO.getSchemaLocation() != null ) {
                dataFilterMap.setSchemaLocation( dataFilterMapMVO.getSchemaLocation() );
            }
            List<DataFilterMapItem> list = dataFilterMapItemMVOListToDataFilterMapItemList1( dataFilterMapMVO.getMappings() );
            if ( list != null ) {
                dataFilterMap.setMappings( list );
            }
        }

        return dataFilterMap;
    }

    protected DataAccessEndpoint dataAccessEndpointMVOToDataAccessEndpoint(DataAccessEndpointMVO dataAccessEndpointMVO) {

        DataAccessEndpoint dataAccessEndpoint = new DataAccessEndpoint();

        if ( dataAccessEndpointMVO != null ) {
            if ( dataAccessEndpointMVO.getUuid() != null ) {
                dataAccessEndpoint.setUuid( dataAccessEndpointMVO.getUuid() );
            }
            if ( dataAccessEndpointMVO.getBaseType() != null ) {
                dataAccessEndpoint.setBaseType( dataAccessEndpointMVO.getBaseType() );
            }
            if ( dataAccessEndpointMVO.getHref() != null ) {
                dataAccessEndpoint.setHref( dataAccessEndpointMVO.getHref() );
            }
            if ( dataAccessEndpointMVO.getSchemaLocation() != null ) {
                dataAccessEndpoint.setSchemaLocation( dataAccessEndpointMVO.getSchemaLocation() );
            }
            if ( dataAccessEndpointMVO.getType() != null ) {
                dataAccessEndpoint.setType( dataAccessEndpointMVO.getType() );
            }
            if ( dataAccessEndpointMVO.getName() != null ) {
                dataAccessEndpoint.name( dataAccessEndpointMVO.getName() );
            }
            if ( dataAccessEndpointMVO.getCategory() != null ) {
                dataAccessEndpoint.category( dataAccessEndpointMVO.getCategory() );
            }
            if ( dataAccessEndpointMVO.getDescription() != null ) {
                dataAccessEndpoint.description( dataAccessEndpointMVO.getDescription() );
            }
            if ( dataAccessEndpointMVO.getEndOperatingDate() != null ) {
                dataAccessEndpoint.endOperatingDate( dataAccessEndpointMVO.getEndOperatingDate() );
            }
            if ( dataAccessEndpointMVO.getAdministrativeState() != null ) {
                dataAccessEndpoint.administrativeState( dataAccessEndpointMVO.getAdministrativeState() );
            }
            if ( dataAccessEndpointMVO.getOperationalState() != null ) {
                dataAccessEndpoint.operationalState( dataAccessEndpointMVO.getOperationalState() );
            }
            if ( dataAccessEndpointMVO.getResourceStatus() != null ) {
                dataAccessEndpoint.resourceStatus( dataAccessEndpointMVO.getResourceStatus() );
            }
            if ( dataAccessEndpointMVO.getUsageState() != null ) {
                dataAccessEndpoint.usageState( dataAccessEndpointMVO.getUsageState() );
            }
            if ( dataAccessEndpointMVO.getValidFor() != null ) {
                dataAccessEndpoint.validFor( dataAccessEndpointMVO.getValidFor() );
            }
            List<Note> list = noteMVOListToNoteList( dataAccessEndpointMVO.getNote() );
            if ( list != null ) {
                dataAccessEndpoint.note( list );
            }
            List<RelatedResourceOrderItem> list1 = relatedResourceOrderItemMVOListToRelatedResourceOrderItemList( dataAccessEndpointMVO.getResourceOrderItem() );
            if ( list1 != null ) {
                dataAccessEndpoint.resourceOrderItem( list1 );
            }
            List<RelatedPlaceRef> list2 = relatedPlaceRefMVOListToRelatedPlaceRefList( dataAccessEndpointMVO.getPlace() );
            if ( list2 != null ) {
                dataAccessEndpoint.place( list2 );
            }
            List<RelatedPartyRefOrPartyRoleRef> list3 = relatedPartyRefOrPartyRoleRefMVOListToRelatedPartyRefOrPartyRoleRefList( dataAccessEndpointMVO.getRelatedParty() );
            if ( list3 != null ) {
                dataAccessEndpoint.relatedParty( list3 );
            }
            List<ResourceRelationship> list4 = resourceRelationshipMVOListToResourceRelationshipList( dataAccessEndpointMVO.getResourceRelationship() );
            if ( list4 != null ) {
                dataAccessEndpoint.resourceRelationship( list4 );
            }
            List<Characteristic> list5 = characteristicMVOListToCharacteristicList( dataAccessEndpointMVO.getResourceCharacteristic() );
            if ( list5 != null ) {
                dataAccessEndpoint.resourceCharacteristic( list5 );
            }
            List<AttachmentRef> list6 = attachmentRefMVOListToAttachmentRefList( dataAccessEndpointMVO.getAttachment() );
            if ( list6 != null ) {
                dataAccessEndpoint.attachment( list6 );
            }
            if ( dataAccessEndpointMVO.getResourceSpecification() != null ) {
                dataAccessEndpoint.resourceSpecification( resourceSpecificationRefMVOToResourceSpecificationRef( dataAccessEndpointMVO.getResourceSpecification() ) );
            }
            if ( dataAccessEndpointMVO.getStartOperatingDate() != null ) {
                dataAccessEndpoint.startOperatingDate( dataAccessEndpointMVO.getStartOperatingDate() );
            }
            if ( dataAccessEndpointMVO.getResourceVersion() != null ) {
                dataAccessEndpoint.resourceVersion( dataAccessEndpointMVO.getResourceVersion() );
            }
            List<Feature> list7 = featureMVOListToFeatureList( dataAccessEndpointMVO.getActivationFeature() );
            if ( list7 != null ) {
                dataAccessEndpoint.activationFeature( list7 );
            }
            if ( dataAccessEndpointMVO.getIntent() != null ) {
                dataAccessEndpoint.intent( intentRefMVOToIntentRef( dataAccessEndpointMVO.getIntent() ) );
            }
            List<ExternalIdentifier> list8 = externalIdentifierMVOListToExternalIdentifierList( dataAccessEndpointMVO.getExternalIdentifier() );
            if ( list8 != null ) {
                dataAccessEndpoint.externalIdentifier( list8 );
            }
            if ( dataAccessEndpointMVO.getValue() != null ) {
                dataAccessEndpoint.value( dataAccessEndpointMVO.getValue() );
            }
            if ( dataAccessEndpointMVO.getUri() != null ) {
                dataAccessEndpoint.setUri( dataAccessEndpointMVO.getUri() );
            }
            if ( dataAccessEndpointMVO.getUriQueryFilter() != null ) {
                dataAccessEndpoint.setUriQueryFilter( dataFilterMapMVOToDataFilterMap1( dataAccessEndpointMVO.getUriQueryFilter() ) );
            }
            if ( dataAccessEndpointMVO.getApiType() != null ) {
                dataAccessEndpoint.setApiType( dataAccessEndpointMVO.getApiType() );
            }
        }

        return dataAccessEndpoint;
    }

    protected PerformanceIndicatorGroupSpecification performanceIndicatorGroupSpecificationMVOToPerformanceIndicatorGroupSpecification(PerformanceIndicatorGroupSpecificationMVO performanceIndicatorGroupSpecificationMVO) {

        PerformanceIndicatorGroupSpecification performanceIndicatorGroupSpecification = new PerformanceIndicatorGroupSpecification();

        if ( performanceIndicatorGroupSpecificationMVO != null ) {
            if ( performanceIndicatorGroupSpecificationMVO.getUuid() != null ) {
                performanceIndicatorGroupSpecification.setUuid( performanceIndicatorGroupSpecificationMVO.getUuid() );
            }
            if ( performanceIndicatorGroupSpecificationMVO.getBaseType() != null ) {
                performanceIndicatorGroupSpecification.setBaseType( performanceIndicatorGroupSpecificationMVO.getBaseType() );
            }
            if ( performanceIndicatorGroupSpecificationMVO.getSchemaLocation() != null ) {
                performanceIndicatorGroupSpecification.setSchemaLocation( performanceIndicatorGroupSpecificationMVO.getSchemaLocation() );
            }
            if ( performanceIndicatorGroupSpecificationMVO.getType() != null ) {
                performanceIndicatorGroupSpecification.setType( performanceIndicatorGroupSpecificationMVO.getType() );
            }
            if ( performanceIndicatorGroupSpecificationMVO.getName() != null ) {
                performanceIndicatorGroupSpecification.setName( performanceIndicatorGroupSpecificationMVO.getName() );
            }
            if ( performanceIndicatorGroupSpecificationMVO.getGroupCategory() != null ) {
                performanceIndicatorGroupSpecification.setGroupCategory( performanceIndicatorGroupSpecificationMVO.getGroupCategory() );
            }
            List<PerformanceIndicatorSpecificationRefOrValue> list = performanceIndicatorSpecificationMVOListToPerformanceIndicatorSpecificationList( performanceIndicatorGroupSpecificationMVO.getPerformanceIndicatorSpecification() );
            if ( list != null ) {
                performanceIndicatorGroupSpecification.setPerformanceIndicatorSpecification( list );
            }
        }

        return performanceIndicatorGroupSpecification;
    }

    protected TrackingRecord trackingRecordMVOToTrackingRecord(TrackingRecordMVO trackingRecordMVO) {

        TrackingRecord trackingRecord = new TrackingRecord();

        if ( trackingRecordMVO != null ) {
            if ( trackingRecordMVO.getUuid() != null ) {
                trackingRecord.setUuid( trackingRecordMVO.getUuid() );
            }
            if ( trackingRecordMVO.getBaseType() != null ) {
                trackingRecord.setBaseType( trackingRecordMVO.getBaseType() );
            }
            if ( trackingRecordMVO.getSchemaLocation() != null ) {
                trackingRecord.setSchemaLocation( trackingRecordMVO.getSchemaLocation() );
            }
            if ( trackingRecordMVO.getType() != null ) {
                trackingRecord.setType( trackingRecordMVO.getType() );
            }
            if ( trackingRecordMVO.getDescription() != null ) {
                trackingRecord.setDescription( trackingRecordMVO.getDescription() );
            }
            List<Characteristic> list = characteristicMVOListToCharacteristicList( trackingRecordMVO.getCharacteristic() );
            if ( list != null ) {
                trackingRecord.setCharacteristic( list );
            }
            if ( trackingRecordMVO.getSystemId() != null ) {
                trackingRecord.setSystemId( trackingRecordMVO.getSystemId() );
            }
            if ( trackingRecordMVO.getTime() != null ) {
                trackingRecord.setTime( trackingRecordMVO.getTime() );
            }
            if ( trackingRecordMVO.getUser() != null ) {
                trackingRecord.setUser( trackingRecordMVO.getUser() );
            }
        }

        return trackingRecord;
    }

    protected FileTransferData fileTransferDataMVOToFileTransferData(FileTransferDataMVO fileTransferDataMVO) {

        FileTransferData fileTransferData = new FileTransferData();

        if ( fileTransferDataMVO != null ) {
            if ( fileTransferDataMVO.getTransportProtocol() != null ) {
                fileTransferData.transportProtocol( fileTransferDataMVO.getTransportProtocol() );
            }
            if ( fileTransferDataMVO.getType() != null ) {
                fileTransferData.setType( fileTransferDataMVO.getType() );
            }
            if ( fileTransferDataMVO.getBaseType() != null ) {
                fileTransferData.setBaseType( fileTransferDataMVO.getBaseType() );
            }
            if ( fileTransferDataMVO.getSchemaLocation() != null ) {
                fileTransferData.setSchemaLocation( fileTransferDataMVO.getSchemaLocation() );
            }
            if ( fileTransferDataMVO.getFileLocation() != null ) {
                fileTransferData.setFileLocation( fileTransferDataMVO.getFileLocation() );
            }
            if ( fileTransferDataMVO.getFileFormat() != null ) {
                fileTransferData.setFileFormat( fileTransferDataMVO.getFileFormat() );
            }
            if ( fileTransferDataMVO.getCompressionType() != null ) {
                fileTransferData.setCompressionType( fileTransferDataMVO.getCompressionType() );
            }
            if ( fileTransferDataMVO.getRetentionPeriod() != null ) {
                fileTransferData.setRetentionPeriod( fileTransferDataMVO.getRetentionPeriod() );
            }
            if ( fileTransferDataMVO.getPackingType() != null ) {
                fileTransferData.setPackingType( fileTransferDataMVO.getPackingType() );
            }
        }

        return fileTransferData;
    }

    protected DayOfWeekRecurrence dayOfWeekRecurrenceMVOToDayOfWeekRecurrence(DayOfWeekRecurrenceMVO dayOfWeekRecurrenceMVO) {

        DayOfWeekRecurrence dayOfWeekRecurrence = new DayOfWeekRecurrence();

        if ( dayOfWeekRecurrenceMVO != null ) {
            if ( dayOfWeekRecurrenceMVO.getType() != null ) {
                dayOfWeekRecurrence.setType( dayOfWeekRecurrenceMVO.getType() );
            }
            if ( dayOfWeekRecurrenceMVO.getBaseType() != null ) {
                dayOfWeekRecurrence.setBaseType( dayOfWeekRecurrenceMVO.getBaseType() );
            }
            if ( dayOfWeekRecurrenceMVO.getSchemaLocation() != null ) {
                dayOfWeekRecurrence.setSchemaLocation( dayOfWeekRecurrenceMVO.getSchemaLocation() );
            }
            if ( dayOfWeekRecurrenceMVO.getDates() != null ) {
                dayOfWeekRecurrence.setDates( dayOfWeekRecurrenceMVO.getDates() );
            }
        }

        return dayOfWeekRecurrence;
    }

    protected List<DayOfWeekRecurrence> dayOfWeekRecurrenceMVOListToDayOfWeekRecurrenceList(List<DayOfWeekRecurrenceMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<DayOfWeekRecurrence> list1 = new ArrayList<DayOfWeekRecurrence>( list.size() );
        for ( DayOfWeekRecurrenceMVO dayOfWeekRecurrenceMVO : list ) {
            list1.add( dayOfWeekRecurrenceMVOToDayOfWeekRecurrence( dayOfWeekRecurrenceMVO ) );
        }

        return list1;
    }

    protected DayOfMonthRecurrence dayOfMonthRecurrenceMVOToDayOfMonthRecurrence(DayOfMonthRecurrenceMVO dayOfMonthRecurrenceMVO) {

        DayOfMonthRecurrence dayOfMonthRecurrence = new DayOfMonthRecurrence();

        if ( dayOfMonthRecurrenceMVO != null ) {
            if ( dayOfMonthRecurrenceMVO.getType() != null ) {
                dayOfMonthRecurrence.setType( dayOfMonthRecurrenceMVO.getType() );
            }
            if ( dayOfMonthRecurrenceMVO.getBaseType() != null ) {
                dayOfMonthRecurrence.setBaseType( dayOfMonthRecurrenceMVO.getBaseType() );
            }
            if ( dayOfMonthRecurrenceMVO.getSchemaLocation() != null ) {
                dayOfMonthRecurrence.setSchemaLocation( dayOfMonthRecurrenceMVO.getSchemaLocation() );
            }
            if ( dayOfMonthRecurrenceMVO.getDates() != null ) {
                dayOfMonthRecurrence.setDates( dayOfMonthRecurrenceMVO.getDates() );
            }
        }

        return dayOfMonthRecurrence;
    }

    protected List<DayOfMonthRecurrence> dayOfMonthRecurrenceMVOListToDayOfMonthRecurrenceList(List<DayOfMonthRecurrenceMVO> list) {
        if ( list == null ) {
            return null;
        }

        List<DayOfMonthRecurrence> list1 = new ArrayList<DayOfMonthRecurrence>( list.size() );
        for ( DayOfMonthRecurrenceMVO dayOfMonthRecurrenceMVO : list ) {
            list1.add( dayOfMonthRecurrenceMVOToDayOfMonthRecurrence( dayOfMonthRecurrenceMVO ) );
        }

        return list1;
    }

    protected MonthlyScheduleDayOfWeekDefinition monthlyScheduleDayOfWeekDefinitionMVOToMonthlyScheduleDayOfWeekDefinition(MonthlyScheduleDayOfWeekDefinitionMVO monthlyScheduleDayOfWeekDefinitionMVO) {

        MonthlyScheduleDayOfWeekDefinition monthlyScheduleDayOfWeekDefinition = new MonthlyScheduleDayOfWeekDefinition();

        if ( monthlyScheduleDayOfWeekDefinitionMVO != null ) {
            if ( monthlyScheduleDayOfWeekDefinitionMVO.getType() != null ) {
                monthlyScheduleDayOfWeekDefinition.setType( monthlyScheduleDayOfWeekDefinitionMVO.getType() );
            }
            if ( monthlyScheduleDayOfWeekDefinitionMVO.getBaseType() != null ) {
                monthlyScheduleDayOfWeekDefinition.setBaseType( monthlyScheduleDayOfWeekDefinitionMVO.getBaseType() );
            }
            if ( monthlyScheduleDayOfWeekDefinitionMVO.getSchemaLocation() != null ) {
                monthlyScheduleDayOfWeekDefinition.setSchemaLocation( monthlyScheduleDayOfWeekDefinitionMVO.getSchemaLocation() );
            }
            List<DayOfMonthRecurrence> list = dayOfMonthRecurrenceMVOListToDayOfMonthRecurrenceList( monthlyScheduleDayOfWeekDefinitionMVO.getDayOfMonthRecurrence() );
            if ( list != null ) {
                monthlyScheduleDayOfWeekDefinition.setDayOfMonthRecurrence( list );
            }
            if ( monthlyScheduleDayOfWeekDefinitionMVO.getRecurringDaySequence() != null ) {
                monthlyScheduleDayOfWeekDefinition.setRecurringDaySequence( monthlyScheduleDayOfWeekDefinitionMVO.getRecurringDaySequence() );
            }
        }

        return monthlyScheduleDayOfWeekDefinition;
    }

    protected ScheduleDefinition scheduleDefinitionMVOToScheduleDefinition(ScheduleDefinitionMVO scheduleDefinitionMVO) {

        ScheduleDefinition scheduleDefinition = new ScheduleDefinition();

        if ( scheduleDefinitionMVO != null ) {
            if ( scheduleDefinitionMVO.getUuid() != null ) {
                scheduleDefinition.setUuid( scheduleDefinitionMVO.getUuid() );
            }
            if ( scheduleDefinitionMVO.getBaseType() != null ) {
                scheduleDefinition.setBaseType( scheduleDefinitionMVO.getBaseType() );
            }
            if ( scheduleDefinitionMVO.getSchemaLocation() != null ) {
                scheduleDefinition.setSchemaLocation( scheduleDefinitionMVO.getSchemaLocation() );
            }
            if ( scheduleDefinitionMVO.getType() != null ) {
                scheduleDefinition.setType( scheduleDefinitionMVO.getType() );
            }
            if ( scheduleDefinitionMVO.getScheduleDefinitionStartTime() != null ) {
                scheduleDefinition.setScheduleDefinitionStartTime( scheduleDefinitionMVO.getScheduleDefinitionStartTime() );
            }
            if ( scheduleDefinitionMVO.getScheduleDefinitionEndTime() != null ) {
                scheduleDefinition.setScheduleDefinitionEndTime( scheduleDefinitionMVO.getScheduleDefinitionEndTime() );
            }
            if ( scheduleDefinitionMVO.getRecurringFrequency() != null ) {
                scheduleDefinition.setRecurringFrequency( scheduleDefinitionMVO.getRecurringFrequency() );
            }
            List<OffsetDateTime> list = scheduleDefinitionMVO.getExcludedDate();
            if ( list != null ) {
                scheduleDefinition.setExcludedDate( new ArrayList<OffsetDateTime>( list ) );
            }
            List<String> list1 = scheduleDefinitionMVO.getExcludedDateString();
            if ( list1 != null ) {
                scheduleDefinition.setExcludedDateString( new ArrayList<String>( list1 ) );
            }
            if ( scheduleDefinitionMVO.getScheduleDefinitionHourRange() != null ) {
                scheduleDefinition.setScheduleDefinitionHourRange( scheduleDefinitionMVO.getScheduleDefinitionHourRange() );
            }
            List<DayOfWeekRecurrence> list2 = dayOfWeekRecurrenceMVOListToDayOfWeekRecurrenceList( scheduleDefinitionMVO.getWeeklyScheduledDefinition() );
            if ( list2 != null ) {
                scheduleDefinition.setWeeklyScheduledDefinition( list2 );
            }
            List<OffsetDateTime> list3 = scheduleDefinitionMVO.getMonthlyScheduleDayOfMonthDefinition();
            if ( list3 != null ) {
                scheduleDefinition.setMonthlyScheduleDayOfMonthDefinition( new ArrayList<OffsetDateTime>( list3 ) );
            }
            List<String> list4 = scheduleDefinitionMVO.getMonthlyScheduleDayOfMonthDefinitionString();
            if ( list4 != null ) {
                scheduleDefinition.setMonthlyScheduleDayOfMonthDefinitionString( new ArrayList<String>( list4 ) );
            }
            if ( scheduleDefinitionMVO.getMonthlyScheduleDayOfWeekDefinition() != null ) {
                scheduleDefinition.setMonthlyScheduleDayOfWeekDefinition( monthlyScheduleDayOfWeekDefinitionMVOToMonthlyScheduleDayOfWeekDefinition( scheduleDefinitionMVO.getMonthlyScheduleDayOfWeekDefinition() ) );
            }
            List<OffsetDateTime> list5 = scheduleDefinitionMVO.getDateScheduleDefintion();
            if ( list5 != null ) {
                scheduleDefinition.setDateScheduleDefintion( new ArrayList<OffsetDateTime>( list5 ) );
            }
            List<String> list6 = scheduleDefinitionMVO.getDateScheduleDefintionString();
            if ( list6 != null ) {
                scheduleDefinition.setDateScheduleDefintionString( new ArrayList<String>( list6 ) );
            }
        }

        return scheduleDefinition;
    }
}
