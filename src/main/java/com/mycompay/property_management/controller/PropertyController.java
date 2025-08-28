package com.mycompay.property_management.controller;


import com.mycompay.property_management.dto.PropertyDTO;
import com.mycompay.property_management.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1")
public class PropertyController {

    @Autowired
    private PropertyService propertyService;

    @RequestMapping("/properties")
    public ResponseEntity save(@RequestBody PropertyDTO propertyDto){
        propertyDto=propertyService.saveProperty(propertyDto);
        ResponseEntity<PropertyDTO> responseEntity=new ResponseEntity<>(propertyDto, HttpStatus.CREATED);
        return responseEntity;

    }
    @GetMapping("/properties")
    public ResponseEntity<List<PropertyDTO>> getAllProperties(@RequestBody PropertyDTO propertyDTO ){
        List<PropertyDTO> propertyList=propertyService.getAllProperties();
        ResponseEntity<List<PropertyDTO>> responseEntity = new ResponseEntity<>(propertyList,HttpStatus.OK);
        return responseEntity;

    }
    @PutMapping("/properties/{propertyId}")
    public ResponseEntity<PropertyDTO> propertyUpdate(@RequestBody PropertyDTO propertyDTO, @PathVariable Long propertyId){
        propertyDTO=propertyService.updateProperty(propertyDTO,propertyId);
        ResponseEntity<PropertyDTO> responseEntity=new ResponseEntity<>(propertyDTO,HttpStatus.CREATED);
        return responseEntity;
    }

    @PatchMapping("/propertiesUpdtDescrptn/{propertyId}")
    public ResponseEntity<PropertyDTO> propertyUpdtDescription(@RequestBody PropertyDTO propertyDTO, @PathVariable Long propertyId){
         propertyDTO=propertyService.updateDescription(propertyDTO,propertyId);
         ResponseEntity<PropertyDTO> responseEntity=new ResponseEntity<>(propertyDTO,HttpStatus.CREATED);
         return responseEntity;

    }

    @PatchMapping("/prpopertiesUpdtPrice/{propertyId}")
    public ResponseEntity<PropertyDTO> propertyUpdtPrice(@RequestBody PropertyDTO propertyDTO, @PathVariable Long propertyId){
        propertyDTO=propertyService.updatePrice(propertyDTO,propertyId);
        ResponseEntity<PropertyDTO> responseEntity=new ResponseEntity<>(propertyDTO,HttpStatus.CREATED);
        return responseEntity;

    }

    @DeleteMapping("/propertyDelete/{propertyId}")
    public void deleteProperties(@PathVariable Long propertyId){
        System.out.println("yes");
        propertyService.deleteProperies(propertyId);

    }
}
