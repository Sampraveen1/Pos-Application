package com.fullstack.service;

import com.fullstack.domain.StoreStatus;
import com.fullstack.exception.UserException;
import com.fullstack.model.Store;
import com.fullstack.model.User;
import com.fullstack.payload.dto.StoreDto;

import java.util.List;

public interface StoreService {

      StoreDto createStore(StoreDto storeDto, User user);
      StoreDto getStoreById(Long id) throws Exception;
      List<StoreDto> getAllStores();
      Store getStoreByAdmin() throws UserException;
      StoreDto updateStore(Long id, StoreDto storeDto) throws Exception;
      void deleteStore(Long id) throws UserException;
      StoreDto getStoreByEmployee() throws UserException;
      StoreDto modernStore(Long id, StoreStatus status) throws Exception;

}
