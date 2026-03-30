package com.smartdocs.rest.service;

import java.util.Optional;
import java.util.Random;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.model.ApplicationDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.Application;
import com.smartdocs.repository.ApplicationRepository;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class ApplicationService {

	@Autowired
	private ApplicationRepository applicationRepository;

	private Random rand = new Random();

	/**
	 * Creates or update a new Application with the provided information.
	 *
	 * @param dto as ApplicationDto carries {@link Application} data to be processed
	 *            for creation
	 * @return {@link JsonResponse}
	 * 
	 * @implNote This method always returns immediately, whether or not the create
	 *           application
	 */

	public JsonResponse createApplication(ApplicationDto applicationCredentialDto) {
		if (applicationCredentialDto != null) {
			Application application = new Application(applicationCredentialDto);
			application.setAppId(UUID.randomUUID().toString());
			application.setAppSecret(getRandomHexString(50));
			applicationRepository.save(application);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Application created successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null", JsonResponse.STATUS_400);
	}

	public JsonResponse updateApplication(ApplicationDto dto, String id) {
		
		Optional<Application> existApplication = applicationRepository.findById(id);
		if (dto != null && existApplication.isPresent()) {
			
			Application application = existApplication.get();
			application.setAppName(dto.getAppName());
			application.setIpWhiteList(dto.getIpWhiteList());
			application.setIpWhiteListEnabled(dto.isIpWhiteListEnabled());
			application.setScope(dto.getScope());
			application.setLogicalSystem(dto.getLogicalSystem());
			application.setEncodingMethod(dto.getEncodingMethod());
			application.setExpiryDate(dto.getExpiryDate());
			applicationRepository.save(application);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Application updated successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null", JsonResponse.STATUS_400);
	}

	/**
	 * retrieves {@link Application} entities in a {@link Page} format
	 * 
	 * @return {@link Page}
	 */

	public Page<Application> getAllApplicationCredentialPages(String orderBy, int pageIndex, int size) {
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, size);
		return applicationRepository.findAll(pageable);
	}

	/**
	 * This method retrieves an {@link Application} and encapsulates it within a
	 * {@link JsonResponse} object data variable
	 * 
	 * @return {@link JsonResponse}
	 */
	public JsonResponse getApplicationCredentialByID(String id) {
		Optional<Application> existApplication = applicationRepository.findById(id);
		return existApplication
				.map(application -> new JsonResponse(application, JsonResponse.RESULT_SUCCESS, "Application Found.",
						JsonResponse.STATUS_200))
				.orElseGet(() -> new JsonResponse(JsonResponse.RESULT_FAILED,
						String.format("The requested resource with ID %s was not found in the Application.", id),
						JsonResponse.STATUS_404));

	}

	/**
	 * This method deletes an {@link Application} from the table.
	 * 
	 * @return {@link JsonResponse}
	 */
	public JsonResponse deleteApplicationCredential(String id) {
		long removeCount = applicationRepository.removeById(id);
		if (removeCount > 0) {
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Activity deleted successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				"The requested resource could not be deleted because it was not found.", JsonResponse.STATUS_404);

	}

	private String getRandomHexString(int numchars) {

		StringBuffer sb = new StringBuffer();
		while (sb.length() < numchars) {
			sb.append(Integer.toHexString(rand.nextInt()));
		}
		return sb.toString().substring(0, numchars);
	}

}
