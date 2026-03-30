package com.smartdocs.socr.services;

import java.util.ArrayList;
import java.util.List;

import com.smartdocs.dto.response.JsonResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.smartdocs.azureopenai.service.AzureOpenAiService;
import com.smartdocs.s1.model.Location;
import com.smartdocs.s1.repository.S1LocationRepository;
import com.smartdocs.socr.model.VectorDocuments;
import com.smartdocs.socr.model.Vendor;
import com.smartdocs.socr.repository.VectorDocumentsRepository;
import com.smartdocs.socr.repository.VendorRepository;

@Service
public class DataMigrationService {

	@Autowired
	private VendorRepository vendorRepository;

	@Autowired
	private VectorDocumentsRepository vectorDocumentRepository;
	
	@Autowired
	private AzureOpenAiService azureOpenAiService;
	
	@Autowired
	private S1LocationRepository locationRepository;
	
	@Bean
	ApplicationRunner applicationRunner(){
	    return a->{
	       System.out.println(vectorDocumentRepository.count());
	    };
	}
	public void insertVectorData(Vendor vendor) throws Exception {
		String documentContent = createDocumentContentVendor(vendor);
		VectorDocuments vectorDocument = new VectorDocuments();
		List<Double> embedding= azureOpenAiService.generateEmbedding("text-embedding-3-small",documentContent).getData().get(0).getEmbedding();
		vectorDocument.setId(vendor.getId());
		vectorDocument.setDocumentName(vendor.getSupplierId());
		vectorDocument.setDocumentContent(documentContent);
		vectorDocument.setSiteId("vendor");
		vectorDocument.setDocumentId("vendor");
		vectorDocument.setPage(1); 
		vectorDocument.setEmbeddings(embedding);
		vectorDocumentRepository.save(vectorDocument);
		
	}
	
	
    @Async
    public void migrateDataVendor() {
        int batchSize = 200;
        int pageNumber = 0;
        Page<Vendor> vendorPage;

        do {
            Pageable pageable = PageRequest.of(pageNumber, batchSize);
            vendorPage = vendorRepository.findAll(pageable);
            List<Vendor> vendors = vendorPage.getContent();

            List<VectorDocuments> vectorsData = new ArrayList<>();

            for (Vendor vendor : vendors) {
                try {
                    String documentContent = createDocumentContentVendor(vendor);
                    VectorDocuments vectorDocument = new VectorDocuments();
                    List<Double> embedding = azureOpenAiService.generateEmbedding("text-embedding-3-small",documentContent).getData().get(0).getEmbedding();
                    
                    vectorDocument.setId(vendor.getId());
                    vectorDocument.setDocumentName(vendor.getSupplierId());
                    vectorDocument.setDocumentContent(documentContent);
                    vectorDocument.setSiteId("vendor");
                    vectorDocument.setDocumentId("vendor");
                    vectorDocument.setPage(1);
                    vectorDocument.setEmbeddings(embedding);
                    
                    vectorsData.add(vectorDocument);
                } catch (Exception e) {
                   
                    e.printStackTrace();
                }
            }

            if (!vectorsData.isEmpty()) {
                vectorDocumentRepository.saveAll(vectorsData);
            }

            pageNumber++;
        } while (vendorPage.hasNext());
        
    }
	
	private String createDocumentContentVendor(Vendor vendor) {
		StringBuilder content = new StringBuilder();
		content.append("VendorId: ").append(vendor.getSupplierId()).append("\n");
		content.append("Vendor Name: ").append(vendor.getName()).append("\n");
		content.append("Vendor Name 2: ").append(vendor.getName2()).append("\n");
		content.append("Address: ").append(vendor.getAddress()).append("\n");
		content.append("GST: ").append(vendor.getGstNo()).append("\n");
		content.append("email: ").append(vendor.getPrimaryEmail()).append("\n");
		content.append("Phone: ").append(vendor.getPhone()).append("\n");
		if (vendor.getBankaccounts() != null) {
			content.append("BankAccounts details : ").append(vendor.getBankaccounts().toString()).append("\n");
		}

		return content.toString();
	}
	 
	public void migrateDataCostCenter() {
		List<Location> allLocation = locationRepository.findAll();
		List<VectorDocuments> vectorsData = new ArrayList<>();

		for (Location location : allLocation) {
			try {
				String documentContent = createLocationDocumentEntry(location);
				VectorDocuments vectorDocument = new VectorDocuments();
				List<Double> embedding = azureOpenAiService.generateEmbedding("text-embedding-3-small", documentContent)
						.getData().get(0).getEmbedding();
				vectorDocument.setId(location.getId());
				vectorDocument.setDocumentName(location.getCostCenter());
				vectorDocument.setDocumentContent(documentContent);
				vectorDocument.setSiteId("CostCenter");
				vectorDocument.setDocumentId(location.getCostCenter());
				vectorDocument.setPage(1);
				vectorDocument.setEmbeddings(embedding);
				vectorsData.add(vectorDocument);
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		vectorDocumentRepository.saveAll(vectorsData);

	}
		
	private String createLocationDocumentEntry(Location location) {
		StringBuilder st = new StringBuilder();
//		st.append("Name: " + location.getName()).append("\n");
		st.append("Address: " + location.getAddress()).append("\n");
//		st.append("Description: " + location.getDescription()).append("\n");
		st.append("CostCenter: " + location.getCostCenter()).append("\n");

		return st.toString();

	}

    public JsonResponse trainVendor(String supplierId) {
		try {
			Vendor vendor = vendorRepository.findBySupplierId(supplierId);
			String documentContent = createDocumentContentVendor(vendor);
			VectorDocuments vectorDocument = new VectorDocuments();
			List<Double> embedding = azureOpenAiService.generateEmbedding("text-embedding-3-small",documentContent).getData().get(0).getEmbedding();
			vectorDocument.setId(vendor.getId());
			vectorDocument.setDocumentName(vendor.getSupplierId());
			vectorDocument.setDocumentContent(documentContent);
			vectorDocument.setSiteId("vendor");
			vectorDocument.setDocumentId("vendor");
			vectorDocument.setPage(1);
			vectorDocument.setEmbeddings(embedding);
			vectorDocumentRepository.save(vectorDocument);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new JsonResponse(JsonResponse.RESULT_SUCCESS,"Vendor Embedding Created", JsonResponse.STATUS_200);
    }
}
