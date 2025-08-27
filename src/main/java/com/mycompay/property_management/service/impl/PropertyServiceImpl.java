package com.mycompay.property_management.service.impl;

import com.mycompay.property_management.converter.PropertyConverter;
import com.mycompay.property_management.dto.PropertyDTO;
import com.mycompay.property_management.entity.PropertyEntity;
import com.mycompay.property_management.repository.PropertyRepository;
import com.mycompay.property_management.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PropertyServiceImpl implements PropertyService {

    @Autowired
    private PropertyRepository propertyRepository;
    @Autowired
    private PropertyConverter propertyConverter;

    @Override
    public PropertyDTO saveProperty(PropertyDTO propertyDTO) {
        PropertyEntity pe =propertyConverter.propertyConvertDtoToEntity(propertyDTO);
        propertyRepository.save(pe);
        propertyDTO=propertyConverter.propertyConvertEntityToDto(pe);
        return propertyDTO;

    }

    @Override
    public List<PropertyDTO> getAllProperties() {
        List<PropertyEntity> propList=(List<PropertyEntity>)propertyRepository.findAll();
        List<PropertyDTO> propertyList = new ArrayList<>();
        for(PropertyEntity pe : propList){
            PropertyDTO dto =propertyConverter.propertyConvertEntityToDto(pe);
            propertyList.add(dto);

        }
        return propertyList;

    }

    @Override
    public PropertyDTO updateProperty(PropertyDTO propertyDTO, Long propertyId) {
       Optional<PropertyEntity> optEn=propertyRepository.findById(propertyId);
       PropertyDTO dto= null;
       if(optEn.isPresent()){
           PropertyEntity pe=optEn.get();
           pe.setTitle(propertyDTO.getTitle());
           pe.setDescription(propertyDTO.getDescription());
           pe.setOwnerName(propertyDTO.getOwnerName());
           pe.setOwnerEmail(propertyDTO.getOwnerEmail());
           pe.setPrice(propertyDTO.getPrice());
           pe.setAddress(propertyDTO.getAddress());
           dto=propertyConverter.propertyConvertEntityToDto(pe);
           propertyRepository.save(pe);
       }
        return dto;
    }

    @Override
    public PropertyDTO updatePrice(PropertyDTO propertyDTO, Long propertyId) {
        Optional<PropertyEntity> optnEn=propertyRepository.findById(propertyId);
        PropertyDTO dto=null;
        if(optnEn.isPresent()){
            PropertyEntity pe=optnEn.get();
            pe.setPrice(propertyDTO.getPrice());
            dto=propertyConverter.propertyConvertEntityToDto(pe);
            propertyRepository.save(pe);
        }
        return dto;
    }

    @Override
    public PropertyDTO updateDescription(PropertyDTO propertyDTO, Long propertyId) {
        Optional<PropertyEntity> optnEn =propertyRepository.findById(propertyId);
        PropertyDTO dto=null;
        if(optnEn.isPresent()){
            PropertyEntity pe = optnEn.get();
            pe.setDescription(propertyDTO.getDescription());
            dto=propertyConverter.propertyConvertEntityToDto(pe);
            propertyRepository.save(pe);
        }
        return dto;
    }

    @Override
    public void deleteProperies(Long propertyId) {
        propertyRepository.deleteById(propertyId);
    }
}
