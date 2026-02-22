package com.fullstack.serviceImpl;

import com.fullstack.domain.StoreStatus;
import com.fullstack.exception.UserException;
import com.fullstack.mapper.StoreMapper;
import com.fullstack.model.Store;
import com.fullstack.model.StoreContact;
import com.fullstack.model.User;
import com.fullstack.payload.dto.StoreDto;
import com.fullstack.repository.StoreRepository;
import com.fullstack.service.StoreService;
import com.fullstack.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StoreServiceImpl implements StoreService {

    private final StoreRepository storeRepository;
    private final UserService userService;

    @Override
    public StoreDto createStore(StoreDto storeDto, User user) {
        Store store = StoreMapper.toEntity(storeDto, user);
        return StoreMapper.toDto(storeRepository.save(store));
    }

    @Override
    public StoreDto getStoreById(Long id) throws Exception {
        Store store = storeRepository.findById(id).orElseThrow(() -> new Exception("Store not found.."));
        return StoreMapper.toDto(store);
    }

    @Override
    public List<StoreDto> getAllStores() {
        List<Store> dtos = storeRepository.findAll();
        return dtos.stream().map(StoreMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public Store getStoreByAdmin() throws UserException {
        User admin = userService.getCurrentUser();
        return storeRepository.findByStoreAdminId(admin.getId());
    }

    @Override
    public StoreDto updateStore(Long id, StoreDto storeDto) throws Exception {
        User admin = userService.getCurrentUser();
        Store existing = storeRepository.findByStoreAdminId(admin.getId());
        if(existing == null){
            throw new Exception("Store not found");
        }
        existing.setBrand(storeDto.getBrand());
        existing.setDescription(storeDto.getDescription());
        if(storeDto.getStoreType() != null){
            existing.setStoreType(storeDto.getStoreType());
        }
        if(storeDto.getContact() != null){
            StoreContact contact = StoreContact.builder()
                    .address(storeDto.getContact().getAddress())
                    .phone(storeDto.getContact().getPhone())
                    .email(storeDto.getContact().getEmail())
                    .build();
            existing.setContact(contact);
        }
        Store updateStore = storeRepository.save(existing);
        return StoreMapper.toDto(updateStore);
    }

    @Override
    public void deleteStore(Long id) throws UserException {
        Store store = getStoreByAdmin();
        storeRepository.delete(store);
    }

    @Override
    public StoreDto getStoreByEmployee() throws UserException {
        User currentUser = userService.getCurrentUser();
        if(currentUser == null){
            throw new UserException("You don't have permission to access this story");
        }
        return StoreMapper.toDto(currentUser.getStore());
    }


    @Override
    public StoreDto modernStore(Long id, StoreStatus status) throws Exception {
        Store store = storeRepository.findById(id).orElseThrow( () -> new Exception("Store not found"));
        store.setStatus(status);
        Store updatedStore = storeRepository.save(store);
        return StoreMapper.toDto(updatedStore);
    }
}
