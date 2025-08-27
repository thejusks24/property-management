package com.mycompay.property_management.service;

import com.mycompay.property_management.dto.PropertyDTO;

import java.util.List;

public interface PropertyService {

    PropertyDTO saveProperty(PropertyDTO propertyDTO);
    List<PropertyDTO> getAllProperties();
    PropertyDTO updateProperty(PropertyDTO propertyDTO,Long propertyId);
    PropertyDTO updatePrice(PropertyDTO propertyDTO,Long propertyId);
    PropertyDTO updateDescription(PropertyDTO propertyDTO, Long propertyId);
    void  deleteProperies(Long propertyId);
}
