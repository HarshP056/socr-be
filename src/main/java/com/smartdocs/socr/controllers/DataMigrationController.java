package com.smartdocs.socr.controllers;

import com.smartdocs.dto.response.JsonResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.socr.services.DataMigrationService;

@RestController
@RequestMapping("/migrate")
public class DataMigrationController {

    @Autowired
    private DataMigrationService dataMigrationService;

    @GetMapping("/start")
    public void migrateData() {
        dataMigrationService.migrateDataVendor();
    }
    
    @GetMapping("/location")
    public String migrateDataLocation() {
    	dataMigrationService.migrateDataCostCenter();
    	return "Data migration started";
    }

    @GetMapping("/train/vendor/{supplierId}")
    public JsonResponse trainVendor(@PathVariable String supplierId) {
        return dataMigrationService.trainVendor(supplierId);
    }
}
