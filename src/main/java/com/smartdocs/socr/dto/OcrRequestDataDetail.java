package com.smartdocs.socr.dto;

import java.util.List;

import com.smartdocs.socr.model.MDIResponse;
import com.smartdocs.socr.model.OCRReqExecutionLog;
import com.smartdocs.socr.model.SOCRRequestData;
import com.smartdocs.socr.model.SOCRResponse;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class OcrRequestDataDetail {

	private SOCRRequestData request;
	private SOCRResponse socrResponse;
	private MDIResponse mdiResponse;
	private List<OCRReqExecutionLog> logs;
	
	public OcrRequestDataDetail(SOCRRequestData request) {
		this.request = request;
	
	}
	private OcrRequestDataDetail(OcrRequestDataDetailBuilder builder) {
		this.request = builder.request;
		this.socrResponse = builder.socrResponse;
		this.mdiResponse = builder.mdiResponse;
	}

	public static class OcrRequestDataDetailBuilder {
		private SOCRRequestData request;
		private SOCRResponse socrResponse;
		private MDIResponse mdiResponse;

		public OcrRequestDataDetailBuilder(SOCRRequestData request) {
			this.request = request;
		}

		public OcrRequestDataDetailBuilder request(SOCRRequestData request) {
			this.request = request;
			return this;
		}

		public OcrRequestDataDetailBuilder socrResponse(SOCRResponse socrResponse) {
			this.socrResponse = socrResponse;
			return this;
		}

		public OcrRequestDataDetailBuilder mdiResponse(MDIResponse mdiResponse) {
			this.mdiResponse = mdiResponse;
			return this;
		}

		public OcrRequestDataDetail build() {
			return new OcrRequestDataDetail(this);
		}
	}

}
