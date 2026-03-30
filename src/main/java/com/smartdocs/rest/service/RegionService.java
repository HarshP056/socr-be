package com.smartdocs.rest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.model.RegionDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.Region;
import com.smartdocs.repository.RegionRepository;

@Service
public class RegionService {

	@Autowired
	private RegionRepository regionRepository;
	
	public JsonResponse createRegion(RegionDto regionDto) {
		if(regionDto != null) {
			Region region = new Region(regionDto);
			regionRepository.save(region);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Region Successfully created", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Data is null", JsonResponse.STATUS_400);
	}

	public List<Region> getAllRegion() {
		return regionRepository.findAll();
	}

	public Region getRegionById(String id) {
		Optional<Region> docIdRange = regionRepository.findById(id);
		return docIdRange.isPresent() ? docIdRange.get() : null;
	}

	public JsonResponse removeRegionById(String id) {
		regionRepository.deleteById(id);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Region deleted successfully", JsonResponse.STATUS_200);
	}

	public JsonResponse updateRegion(String id, RegionDto regionDto) {
		if(regionRepository.existsById(id) && regionDto != null) {
			Region region = new Region(regionDto);
			region.setId(id);
			regionRepository.save(region);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Region Successfully updated", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Requested resosurce with %id not present", JsonResponse.STATUS_400);
	}

}
