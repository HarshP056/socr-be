package com.smartdocs.service.util;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.SequenceDao;
import com.smartdocs.model.Channels;
import com.smartdocs.model.DocIdRange;
import com.smartdocs.model.LogicalSystem;
import com.smartdocs.model.helper.DocIdConfigField;
import com.smartdocs.repository.LogicalSystemRepository;

@Service
public class DocIdGenerationLogicUtil {
	
	public static final String REGION = "Region";
	public static final String INVOICE_CATEGORY = "Invoice Category";
	public static final String PLANT = "Plant";


	@Autowired
	private LogicalSystemRepository logicalSystemRepository;
	
	@Autowired
	private SequenceDao sequenceDao;
	
	public long getDocId(Channels channel, String subject, ZonedDateTime date) {
		String system = channel.getLogicalSystem();
		Optional<LogicalSystem> logicalSystemOpt = logicalSystemRepository.findById(system);
		if(logicalSystemOpt.isPresent()) {
			LogicalSystem logicalSystem = logicalSystemOpt.get();
			String docIdLogicType = logicalSystem.getDocIdLogicType();
			if(docIdLogicType.equalsIgnoreCase(DocIdRange.DOC_ID_LOGIC_COMMON)) {
				return commonDocIdLogic();
			}
			else if (docIdLogicType.equalsIgnoreCase(DocIdRange.DOC_ID_LOGIC_PLANT_FISCAL_YR)) {
				return plantAndFiscalYrBasedLogic(channel,subject, date);
			}
			else if (docIdLogicType.equalsIgnoreCase(DocIdRange.DOC_ID_LOGIC_PO_NPO)) {
				return poAndNPOBasedLogic(channel);	
			}
			else {
				return regionBasedLogic(channel);
			}
		}
		return 0;
	}
	
	private long commonDocIdLogic() {
		return sequenceDao.getNextSequenceId(DocIdRange.INVOICE);
	} 
	
	private long plantAndFiscalYrBasedLogic(Channels channel, String subject, ZonedDateTime date) {
		List<DocIdConfigField> docIdFieldConfig = channel.getDocIdFieldConfig();
		for(DocIdConfigField field : docIdFieldConfig) {
			if(field.getField().equalsIgnoreCase(PLANT)) {
				String plant = getPlantFromSubject(subject);
				String fiscalYear = getFiscalYear(date);
				sequenceDao.getPlantBasedNextSequenceId(DocIdRange.INVOICE, plant, fiscalYear);
			}
		}
		return 0;
	}
 
	private String getPlantFromSubject(String subject) {
		if(subject.startsWith("[EXT]")) {
			 return subject.substring(5, 9);
		 }
		 else {
			 return subject.substring(0, 4);
		 }		
	}

	public String getFiscalYear(ZonedDateTime zdt) {
		if (zdt == null) {
			zdt = ZonedDateTime.now();
		}
		int currentMonth = zdt.getMonthValue();
		int fiscalYear = zdt.getYear();
		if (currentMonth > 3) {
			fiscalYear += 1;
		}
		return fiscalYear + "";
	}
	
	private long poAndNPOBasedLogic(Channels channel) {
		List<DocIdConfigField> docIdFieldConfig = channel.getDocIdFieldConfig();
		for(DocIdConfigField field : docIdFieldConfig) {
			if(field.getField().equalsIgnoreCase(INVOICE_CATEGORY)) {
				String value = field.getValue();
				sequenceDao.getRegionNextSequenceId(DocIdRange.INVOICE, value);
			}
		}
		return 0;
	}

	private long regionBasedLogic(Channels channel) {
		List<DocIdConfigField> docIdFieldConfig = channel.getDocIdFieldConfig();
		for(DocIdConfigField field : docIdFieldConfig) {
			if(field.getField().equalsIgnoreCase(REGION)) {
				String value = field.getValue();
				sequenceDao.getRegionNextSequenceId(DocIdRange.INVOICE, value);
			}
		}
		return 0;
	}


}
