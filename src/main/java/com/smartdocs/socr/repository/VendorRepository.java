package com.smartdocs.socr.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.Vendor;

@Repository
public interface VendorRepository extends MongoRepository<Vendor, String>{

	Vendor findBySupplierIdAndLogicalSystem(String supplierId, String logicalSystem);

	Vendor findBySupplierId(String vendorId);
	
	Vendor findByGstNoAndLogicalSystem(String gst, String logicalSystem);
	
	Vendor findByGstNo(String vendorGst);

    Vendor findFirstByGstNo(String trim);
}
