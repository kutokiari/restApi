package com.restapi.rest.services;

import com.restapi.rest.dto.DtoEntity;
import com.restapi.rest.dto.DtoEntityIU;

import java.util.List;

public interface IEntityService {

    public DtoEntity saveEntity(DtoEntityIU dtoEntityIU);

    public List<DtoEntity> getEntityList();

    public List<DtoEntity> getEntityWithParams(String firstName, String lastName);

    public DtoEntity getEntityById(Integer id);

    public void deleteEntityById(Integer id);

    public DtoEntity updateEntity(Integer id, DtoEntityIU dtoEntityIU);
}
