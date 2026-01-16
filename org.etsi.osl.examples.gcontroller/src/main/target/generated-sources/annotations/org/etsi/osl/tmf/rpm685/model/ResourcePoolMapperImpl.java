package org.etsi.osl.tmf.rpm685.model;

import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-28T17:39:05+0000",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.17 (Ubuntu)"
)
public class ResourcePoolMapperImpl implements ResourcePoolMapper {

    @Override
    public ResourcePool fromResourcePoolDTO(ResourcePoolUpdate rpdto) {

        ResourcePool resourcePool = new ResourcePool();

        if ( rpdto != null ) {
            if ( rpdto.getName() != null ) {
                resourcePool.setName( rpdto.getName() );
            }
            if ( rpdto.getDescription() != null ) {
                resourcePool.setDescription( rpdto.getDescription() );
            }
            if ( rpdto.getCapacity() != null ) {
                resourcePool.setCapacity( rpdto.getCapacity() );
            }
        }

        return resourcePool;
    }

    @Override
    public ResourcePool updateResourcePool(ResourcePool entity, ResourcePoolUpdate updateEntity) {

        if ( updateEntity != null ) {
            if ( updateEntity.getName() != null ) {
                entity.setName( updateEntity.getName() );
            }
            if ( updateEntity.getDescription() != null ) {
                entity.setDescription( updateEntity.getDescription() );
            }
            if ( updateEntity.getCapacity() != null ) {
                entity.setCapacity( updateEntity.getCapacity() );
            }
        }

        return entity;
    }
}
