package com.smartdocs.azureopenai.dto;

import java.util.List;

import lombok.Data;

@Data
public class CompletionResponseDTO {

	private List<Choice> choices;
	private long created;
	private String id;
	private String model;
	private String object;
	private List<PromptFilterResult> prompt_filter_results;
	private String system_fingerprint;
	private Usage usage;

	@Data
	public static class Choice {
		private ContentFilterResults content_filter_results;
		private String finish_reason;
		private int index;
		private Object logprobs;
		private Message message;

		@Data
		public static class ContentFilterResults {
			private FilterResult hate;
			private FilterResult protected_material_code;
			private FilterResult protected_material_text;
			private FilterResult self_harm;
			private FilterResult sexual;
			private FilterResult violence;
		}

		@Data
		public static class Message {
			private String content;
			private String role;
		}

		@Data
		public static class FilterResult {
			private boolean filtered;
			private String severity;
			private boolean detected; // Optional
		}
	}

	@Data
	public static class PromptFilterResult {
		private int prompt_index;
		private Choice.ContentFilterResults content_filter_results;
	}

	@Data
	public static class Usage {
		private int completion_tokens;
		private int prompt_tokens;
		private int total_tokens;
	}
}