package com.fullstack.mapper;

import com.fullstack.model.Store;
import com.fullstack.model.User;
import com.fullstack.payload.dto.StoreDto;

public class StoreMapper {

    public static StoreDto toDto(Store store){
            StoreDto storeDto = new StoreDto();
            storeDto.setId(store.getId());
            storeDto.setBrand(store.getBrand());
            storeDto.setDescription(store.getDescription());
            storeDto.setStoreAdmin(UserMapper.toDTO(store.getStoreAdmin()));
            storeDto.setStoreType(store.getStoreType());
            storeDto.setContact(store.getContact());
            storeDto.setCreateAt(store.getCreateAt());
            storeDto.setUpdateAt(store.getUpdateAt());
            storeDto.setStatus(store.getStatus());
            return storeDto;
    }


    public static Store toEntity(StoreDto storeDto, User storeAdmin){
       Store store = new Store();
       store.setId(storeDto.getId());
       store.setBrand(storeDto.getBrand());
       storeDto.setDescription(storeDto.getDescription());
       store.setStoreAdmin(storeAdmin);
       store.setStoreType(storeDto.getStoreType());
       store.setContact(storeDto.getContact());
       store.setCreateAt(storeDto.getCreateAt());
       store.setUpdateAt(storeDto.getUpdateAt());
       return store;
    }
}
