package com.restapi.rest.services.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.restapi.rest.dto.DtoEntity;
import com.restapi.rest.dto.DtoEntityIU;
import com.restapi.rest.entities.EntityC;
import com.restapi.rest.repository.EntityRepository;
import com.restapi.rest.services.IEntityService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EntityServiceImpl implements IEntityService {

    @Autowired
    private EntityRepository entityRepository;

    @Override
    public DtoEntity saveEntity(DtoEntityIU dtoEntityIU){
        EntityC dbEntity = new EntityC();
        Integer newId = entityRepository.findMaxId() + 1;
        dbEntity.setId(newId);
        BeanUtils.copyProperties(dtoEntityIU, dbEntity);
        entityRepository.save(dbEntity);

        DtoEntity dtoEntity = new DtoEntity();
        BeanUtils.copyProperties(dbEntity,dtoEntity);
        return dtoEntity;
    }

    @Override
    public List<DtoEntity> getEntityList() {
        List<DtoEntity> dtoEntityList = new ArrayList<>();
        List<EntityC> EntityList =  entityRepository.findAll();
        for (EntityC Entity : EntityList) {
            DtoEntity dtoEntity = new DtoEntity();
            BeanUtils.copyProperties(Entity,dtoEntity);
            dtoEntityList.add(dtoEntity);
        }
        return  dtoEntityList;
    }

    @Override
    public List<DtoEntity> getEntityWithParams(String firstName, String lastName) {
        List<DtoEntity> dtoEntityList = new ArrayList<>();
        List<EntityC> EntityList = entityRepository.findAll();
        if(firstName == null && lastName == null){
            return dtoEntityList;
        }
        for(EntityC Entity : EntityList){
            DtoEntity dtoEntity = new DtoEntity();
            if(firstName != null && lastName != null){
                if(Entity.getFirstName().equalsIgnoreCase(firstName) && Entity.getLastName().equalsIgnoreCase(lastName)){
                    BeanUtils.copyProperties(Entity,dtoEntity);
                    dtoEntityList.add(dtoEntity);
                }
            }
            if(firstName != null && lastName == null){
                if(Entity.getFirstName().equalsIgnoreCase(firstName)){
                    BeanUtils.copyProperties(Entity,dtoEntity);
                    dtoEntityList.add(dtoEntity);
                }
            }
            if(firstName == null && lastName != null){
                if(Entity.getLastName().equalsIgnoreCase(lastName)){
                    BeanUtils.copyProperties(Entity,dtoEntity);
                    dtoEntityList.add(dtoEntity);
                }
            }
        }
        return  dtoEntityList;
    }

    @Override
    public DtoEntity getEntityById(Integer id) {
        DtoEntity dtoEntity = new DtoEntity();
        Optional<EntityC> Entity = entityRepository.findById(id);
        if (Entity.isPresent()) {
            BeanUtils.copyProperties(Entity.get(),dtoEntity);
            return  dtoEntity;
        }
        return null;
    }

    @Override
    public void deleteEntityById(Integer id) {
        entityRepository.deleteById(id);
    }

    @Override
    public DtoEntity updateEntity(Integer id, DtoEntityIU dtoEntityIU) {
        DtoEntity dtoEntity = new DtoEntity();
        Optional<EntityC> Entity = entityRepository.findById(id);
        if(Entity.isPresent()){
            EntityC dbEntity = Entity.get();
            BeanUtils.copyProperties(dtoEntityIU,dbEntity);
            entityRepository.save(dbEntity);

            BeanUtils.copyProperties(dbEntity,dtoEntity);
            return  dtoEntity;
        }
        return null;
    }
}