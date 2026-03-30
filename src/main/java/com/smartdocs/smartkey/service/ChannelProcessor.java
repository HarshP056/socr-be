package com.smartdocs.smartkey.service;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;

import com.smartdocs.dto.response.JsonResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.CustomDTO;
import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.log.model.SpringJobLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.SpringJobDetail;
import com.smartdocs.mongo.Site24By7;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.repository.InvoiceBufferRepository;
import com.smartdocs.repository.Site24By7repo;
import com.smartdocs.repository.SpringJobLogRepository;
import com.smartdocs.repository.SpringJobRepository;
import com.smartdocs.rest.service.ChannelService;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.s1.repository.S1InvoiceBufferRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Service
@EnableScheduling
public class ChannelProcessor {
	
	@Value("${readMail.fixedDelay}")
    private long readMailFixedDelay;
	
	@Value("${splitPage.fixedDelay}")
    private long splitPageFixedDelay;
	
	@Value("${sendToOCR.fixedDelay}")
    private long sendToOCRFixedDelay;
	
	@Value("${ocrRecognition.fixedDelay}")
    private long ocrRecognitionFixedDelay;
	
	@Autowired
	private ChannelRepository channelRepository;

	@Autowired
	private EmailChannelProcessor emailChannelProcessor;
	
	@Autowired
	private FTPChannelProcessor ftpChannelProcessor;

	@Autowired
	private ProcessDocumentService processDocumentService;
	
	
	@Autowired
	private  ExceptionLogService exceptionLogService;
	
	@Autowired
	private SpringJobRepository springJobRepository;
	
	@Autowired
	private SpringJobLogRepository springJobLogRepository;
	
	@Autowired
	private ChannelService channelService;
	
	@Autowired
	private RestBasedProcessor restBasedProcessor;
	
	@Autowired
	private LocalFileProcessor localFileProcessor;
	
	@Autowired
	private NetworkFileProcessor networkFileProcessor;
	
	@Autowired
	private InvoiceBufferRepository invoiceBufferRepository;
	
	@Autowired
	private S1InvoiceBufferRepository s1InvoiceBufferRepository;
	
	@Autowired
	private Site24By7repo site24By7repo;

	@Autowired
	private ThreadPoolTaskScheduler taskScheduler;


	@Scheduled(fixedDelayString = "${readMail.fixedDelay}")
	public String process() {
		log.info("Read Email Job Started.");

		log.info("Thread Name: " + Thread.currentThread().getName());
		log.info("Queue size: " + taskScheduler.getScheduledThreadPoolExecutor().getQueue().size());
		log.info("Queue isEmpty: " + taskScheduler.getScheduledThreadPoolExecutor().getQueue().isEmpty());
		log.info("Queue remaining capacity: " + taskScheduler.getScheduledThreadPoolExecutor().getQueue().remainingCapacity());
		log.info("Pool size: " + taskScheduler.getScheduledThreadPoolExecutor().getPoolSize());
		log.info("Active threads: " + taskScheduler.getScheduledThreadPoolExecutor().getActiveCount());

		String status = "";
		Site24By7 data = new Site24By7("60000");
		site24By7repo.save(data);

		SpringJobDetail springJobDetail = springJobRepository.findByJob(SpringJobDetail.READ_EMAIL);
		ZonedDateTime startTime = ZonedDateTime.now();
		try {
			log.info("inside try");
			List<Channels> channels = channelService.getChannel(Channels.MODE_AUTO, true);
			for (Channels channel : channels) {
				process(channel,ChannelExecutionLog.EX_TYPE_AUTO);
			}
			status = "SUCCESS";
			SpringJobLog springJobLog = new SpringJobLog();
			if("SUCCESS".equals(status)) {
				springJobLog.setStatus(status);
			}
			springJobLog.setStartTime(startTime);
			springJobLog.setEndTime(ZonedDateTime.now());
			if(springJobDetail != null) {
				springJobLog.setCronExpr(springJobDetail.getCronExpession());
				springJobLog.setType(springJobDetail.getCronType());
				springJobLog.setJobId(springJobDetail.getJobName());
			}
			springJobLog.setDateTime(ZonedDateTime.now());
			springJobLogRepository.save(springJobLog);
			log.info("Read Email Job Ended");
			return status;
		} catch (Exception e) {
			e.printStackTrace();
			log.info("ChannelProcessor:process, exception occurred in email process schedular");
			exceptionLogService.addLog("Channel ID", e, "ProcessChannel");
			status = "FAILED";
			log.info("Read Email Job Ended");
			return status;
		}
		
	}

	public void process(String channelId,int executionMode) {
		try {
			log.info("Process Channel :{}", channelId);
			Optional<Channels> channel = channelRepository.findById(channelId);
			if(channel.isPresent() ) {
				process(channel.get(),executionMode);
			}			
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Channel:"+channelId, e, "ProcessChannel");
		}
	}
		
	public void process(Channels channel,int executionMode) {
		try {
			log.info("Channel Type :{}", channel.getType());
			if (Channels.CHANNEL_TYPE_EMAIL.equalsIgnoreCase(channel.getType())) {
				emailChannelProcessor.process(channel,executionMode);
			} else if (Channels.CHANNEL_TYPE_FTP.equalsIgnoreCase(channel.getType())) {
				ftpChannelProcessor.process(channel,executionMode);
			} else if (Channels.CHANNEL_TYPE_LOCAL_FILE.equalsIgnoreCase(channel.getType())) {
				localFileProcessor.process(channel, executionMode);
			} else if (Channels.CHANNEL_TYPE_NETWORK_FILE.equalsIgnoreCase(channel.getType())) {
				networkFileProcessor.process(channel, executionMode);
			}

		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Channel:"+channel.getId(), e, "ProcessChannel");
		}
	}

	@Scheduled(fixedDelayString = "${ocrRecognition.fixedDelay}")
	public String updateOCRInvoices() {
		log.info("Update OCR Job Started.");

		log.info("Read Email Job Started.");
		log.info("Thread Name: " + Thread.currentThread().getName());
		log.info("Queue size: " + taskScheduler.getScheduledThreadPoolExecutor().getQueue().size());
		log.info("Queue isEmpty: " + taskScheduler.getScheduledThreadPoolExecutor().getQueue().isEmpty());
		log.info("Queue remaining capacity: " + taskScheduler.getScheduledThreadPoolExecutor().getQueue().remainingCapacity());
		log.info("Pool size: " + taskScheduler.getScheduledThreadPoolExecutor().getPoolSize());
		log.info("Active threads: " + taskScheduler.getScheduledThreadPoolExecutor().getActiveCount());

		String status = "";
		SpringJobDetail springJobDetail = springJobRepository.findByJob(SpringJobDetail.RECOGNIZE_OCR);
		ZonedDateTime startTime = ZonedDateTime.now();
		try {
			log.info("====UpdateOCRInvoices====");
			processDocumentService.updateOCRInvoices();
			status = "SUCCESS";
			SpringJobLog springJobLog = new SpringJobLog();
			if("SUCCESS".equals(status)) {
				springJobLog.setStatus(status);
			}
			springJobLog.setStartTime(startTime);
			springJobLog.setEndTime(ZonedDateTime.now());
			if(springJobDetail != null) {
				springJobLog.setCronExpr(springJobDetail.getCronExpession());
				springJobLog.setType(springJobDetail.getCronType());
				springJobLog.setJobId(springJobDetail.getJobName());
			}
			springJobLog.setDateTime(ZonedDateTime.now());
			springJobLogRepository.save(springJobLog);
			log.info("Update OCR Job Ended.");
			return status;
		} catch (Exception e) {
			e.printStackTrace();
			status = "FAILED";
			log.info("Update OCR Job Ended.");
			return status;
		}

	}
	
	@Scheduled(fixedDelayString = "${sendToOCR.fixedDelay}")
	public String updateInitInvoices() {
		log.info("Update INIT Job Started.");

		log.info("Read Email Job Started.");
		log.info("Thread Name: " + Thread.currentThread().getName());
		log.info("Queue size: " + taskScheduler.getScheduledThreadPoolExecutor().getQueue().size());
		log.info("Queue isEmpty: " + taskScheduler.getScheduledThreadPoolExecutor().getQueue().isEmpty());
		log.info("Queue remaining capacity: " + taskScheduler.getScheduledThreadPoolExecutor().getQueue().remainingCapacity());
		log.info("Pool size: " + taskScheduler.getScheduledThreadPoolExecutor().getPoolSize());
		log.info("Active threads: " + taskScheduler.getScheduledThreadPoolExecutor().getActiveCount());

		String status = "";
		SpringJobDetail springJobDetail = springJobRepository.findByJob(SpringJobDetail.SEND_TO_OCR);
		ZonedDateTime startTime = ZonedDateTime.now();
		try {
			log.info("====updateInitInvoices====");
			processDocumentService.updateInitInvoices();
			status = "SUCCESS";
			SpringJobLog springJobLog = new SpringJobLog();
			if("SUCCESS".equals(status)) {
				springJobLog.setStatus(status);
			}
			springJobLog.setStartTime(startTime);
			springJobLog.setEndTime(ZonedDateTime.now());
			if(springJobDetail != null) {
				springJobLog.setCronExpr(springJobDetail.getCronExpession());
				springJobLog.setType(springJobDetail.getCronType());
				springJobLog.setJobId(springJobDetail.getJobName());
			}
			springJobLog.setDateTime(ZonedDateTime.now());
			springJobLogRepository.save(springJobLog);
			log.info("Update INIT Job Ended.");
			return status;
		} catch (Exception e) {
			e.printStackTrace();
			status = "FAILED";
			log.info("Update INIT Job Ended.");
			return status;
		}
		
	}

	public String updateInvoicesLineLevel(Long id) {
		try {
			log.info("====updateInitInvoices====");
			processDocumentService.updateInvoicesLineLevel(id);	
			return "SUCCESS";
		} catch (Exception e) {
			e.printStackTrace();
			return "FAILED";
		}
	}
	
	@Scheduled(fixedDelayString = "${splitPage.fixedDelay}")
	public String updateNewInvoices() {
		log.info("Update NEW Job Started.");

		log.info("Read Email Job Started.");
		log.info("Thread Name: " + Thread.currentThread().getName());
		log.info("Queue size: " + taskScheduler.getScheduledThreadPoolExecutor().getQueue().size());
		log.info("Queue isEmpty: " + taskScheduler.getScheduledThreadPoolExecutor().getQueue().isEmpty());
		log.info("Queue remaining capacity: " + taskScheduler.getScheduledThreadPoolExecutor().getQueue().remainingCapacity());
		log.info("Pool size: " + taskScheduler.getScheduledThreadPoolExecutor().getPoolSize());
		log.info("Active threads: " + taskScheduler.getScheduledThreadPoolExecutor().getActiveCount());

		String status = "";
		SpringJobDetail springJobDetail = springJobRepository.findByJob(SpringJobDetail.SPLIT_PAGE);
		ZonedDateTime startTime = ZonedDateTime.now();
		try {
			log.info("====updateNewInvoices====");
			processDocumentService.updateNewInvoices();
			status = "SUCCESS";
			SpringJobLog springJobLog = new SpringJobLog();
			if("SUCCESS".equals(status)) {
				springJobLog.setStatus(status);
			}
			springJobLog.setStartTime(startTime);
			springJobLog.setEndTime(ZonedDateTime.now());
			if(springJobDetail != null) {
				springJobLog.setCronExpr(springJobDetail.getCronExpession());
				springJobLog.setType(springJobDetail.getCronType());
				springJobLog.setJobId(springJobDetail.getJobName());
			}
			springJobLog.setDateTime(ZonedDateTime.now());
			springJobLogRepository.save(springJobLog);
			log.info("Update NEW Job Ended.");
			return status;
		} catch (Exception e) {
			e.printStackTrace();
			status = "FAILED";
			log.info("Update NEW Job Ended.");
			return status;
		}
		
	}

	public void testMailRead(String channelId) {
	    try {
	        log.info("Process Test Mail Read :: testMailRead {} ", channelId);
	        Optional<Channels> channel = channelRepository.findById(channelId);
	        if (channel.isPresent()) {
	            Channels channelObject = channel.get();
	            log.info("Channel Processor : channelType {} ", channelObject.getType());
	            if (Channels.CHANNEL_TYPE_EMAIL.equalsIgnoreCase(channelObject.getType())) {
	                emailChannelProcessor.testMailRead(channelObject);
	            }
	        } else {
	            log.error("Channel not found for channelId: {}", channelId);
	        }
	    } catch (Exception e) {
	        log.error("Error processing testMailRead for channelId: {}", channelId, e);
	    }
	}
	
	public void submitScannedDocument(CustomDTO data, Channels channels, int executionMode) {
		try {
			process(channels,executionMode, data);	
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Channel:"+channels.getId(), e, "ProcessChannel");
		}	
	}

	private void process(Channels channel, int executionMode, CustomDTO data) {
		try {
			if (Channels.CHANNEL_TYPE_REST_BASED.equalsIgnoreCase(channel.getType())) {
				restBasedProcessor.process(channel, executionMode, data);
			}
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Channel:"+channel.getId(), e, "ProcessChannel");
		}
	}

	@Scheduled(fixedDelay = 30000)
	public String getS1Ack() {
		try {
			log.info("====getS1Ack====");
			getS1AckResult();
			return "SUCCESS";
		} catch (Exception e) {
			e.printStackTrace();
			return "FAILED";
		}		
	}

	private void getS1AckResult() {
		List<com.smartdocs.s1.model.InvoiceBuffer> s1InvBuffer = s1InvoiceBufferRepository.findAllByStatusAndIsSAPSynchACK(InvoiceBuffer.STATUS_PROCESSED, true);
		if(!s1InvBuffer.isEmpty()) {
			for(com.smartdocs.s1.model.InvoiceBuffer invoiceBuffer : s1InvBuffer) {
				Optional<InvoiceBuffer> invBuffer = invoiceBufferRepository.findByRequestId(Long.valueOf(invoiceBuffer.getSspInvoiceReferenceNo()));
				if(invBuffer.isPresent()) {
					InvoiceBuffer inv = invBuffer.get();
					inv.setStatus(InvoiceBuffer.STATUS_PROCESSED);
	                invoiceBufferRepository.save(inv);
				}

			}
		}
		
	}

	public JsonResponse submitDocument(MultipartFile invoice, MultipartFile metaFile, int exTypeManual) {
		Channels channel =  channelRepository.findOneByUsernameId(Channels.REST_BASED_CHANNEL);
		try {
			return process(invoice,metaFile, exTypeManual, channel);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Channel:"+channel.getUsernameId(), e, "ProcessChannel");
		}
        return null;
    }

	private JsonResponse process(MultipartFile invoice, MultipartFile metaFile, int executionMode, Channels channel) {
		try {
			if (Channels.CHANNEL_TYPE_REST_BASED.equalsIgnoreCase(channel.getType())) {
				return restBasedProcessor.processDocument(channel, executionMode, invoice, metaFile);
			}
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Channel:"+channel.getId(), e, "ProcessChannel");
		}
        return null;
    }
}
