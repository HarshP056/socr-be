package com.smartdocs.socr.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;
import org.springframework.stereotype.Service;

import com.smartdocs.socr.dto.KeyValuePair;
import com.smartdocs.socr.dto.Table;
import com.smartdocs.socr.model.MDIResponse;
import com.smartdocs.socr.model.MdiResponsePreview;
import com.smartdocs.socr.model.Rules;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.dto.DocumentDto;
import com.smartdocs.socr.dto.Fields;

@Service
public class JSEngineService {

	public String scriptCustomField(MDIResponse mdiResponse, OCRProjectFieldMapping mapping) {

		List<KeyValuePair> keyValuePairs = mdiResponse.getKeyValuePairs();
		List<Table> tables = mdiResponse.getTables();
		
		Map<String, String> hashMap = new HashMap<>();
		for (KeyValuePair keyValuePair : keyValuePairs) {
			hashMap.put(keyValuePair.getKey().getContent(), keyValuePair.getValue().getContent());
		}
		String result = "";

		try {
			System.setProperty("polyglot.engine.WarnInterpreterOnly", "false");
			try (Context context = Context.newBuilder("js").option("engine.WarnInterpreterOnly", "false")
					.allowAllAccess(true).build()) {

				context.eval("js", mapping.getScript());

				Set<String> members = context.getBindings("js").getMemberKeys();
				String functionName = "";
				Value value = null;

				for (String member : members) {
					value = context.getBindings("js").getMember(member);
					if (value.canExecute()) {
						functionName = member;
					}

				}

				Value function = context.getBindings("js").getMember(functionName);
				Value jsFieldMap = context.eval("js", "({})");
				hashMap.forEach(jsFieldMap::putMember);
				Value jsResult = function.execute(jsFieldMap,tables);
				result =  jsResult.isNull() ? null : jsResult.asString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	public String scriptCustomField(MdiResponsePreview mdiResponse, OCRProjectFieldMapping mapping) {

		List<com.smartdocs.socr.preview.dto.KeyValuePair> keyValuePairs = mdiResponse.getKeyValuePairs();
		List<com.smartdocs.socr.preview.dto.Table> tables = mdiResponse.getTables();
		
		Map<String, String> hashMap = new HashMap<>();
		for (com.smartdocs.socr.preview.dto.KeyValuePair keyValuePair : keyValuePairs) {
			hashMap.put(keyValuePair.getKey().getContent(), keyValuePair.getValue().getContent());
		}
		String result = "";
		
		try {
			System.setProperty("polyglot.engine.WarnInterpreterOnly", "false");
			try (Context context = Context.newBuilder("js").option("engine.WarnInterpreterOnly", "false")
					.allowAllAccess(true).build()) {

				context.eval("js", mapping.getScript());

				Set<String> members = context.getBindings("js").getMemberKeys();
				String functionName = "";
				Value value = null;
				
				for (String member : members) {
					value = context.getBindings("js").getMember(member);
					if (value.canExecute()) {
						functionName = member;
					}
					
				}
				
				Value function = context.getBindings("js").getMember(functionName);
				Value jsFieldMap = context.eval("js", "({})");
				hashMap.forEach(jsFieldMap::putMember);
				Value jsResult = function.execute(jsFieldMap,tables);
				result =  jsResult.isNull() ? null : jsResult.asString();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	
	public String executeLineItemScriptRules(MDIResponse mdiResponse,Rules rule) {
		
		List<KeyValuePair> keyValuePairs = mdiResponse.getKeyValuePairs();
		List<Table> tables = mdiResponse.getTables();
		
		Map<String, String> hashMap = new HashMap<>();
		for (KeyValuePair keyValuePair : keyValuePairs) {
			hashMap.put(keyValuePair.getKey().getContent(), keyValuePair.getValue().getContent());
		}
		String result = "";
		
		try {
			System.setProperty("polyglot.engine.WarnInterpreterOnly", "false");
			try (Context context = Context.newBuilder("js").option("engine.WarnInterpreterOnly", "false")
					.allowAllAccess(true).build()) {
				
				context.eval("js", rule.getScriptValue());
				
				Set<String> members = context.getBindings("js").getMemberKeys();
				String functionName = "";
				Value value = null;
				
				for (String member : members) {
					value = context.getBindings("js").getMember(member);
					if (value.canExecute()) {
						functionName = member;
					}
					
				}
				
				Value function = context.getBindings("js").getMember(functionName);
				Value jsFieldMap = context.eval("js", "({})");
				hashMap.forEach(jsFieldMap::putMember);
				Value jsResult = function.execute(jsFieldMap,tables);
				result =  jsResult.isNull() ? null : jsResult.asString();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	public String executeLineItemScriptRules(MdiResponsePreview mdiResponse,Rules rule) {
		
		List<com.smartdocs.socr.preview.dto.KeyValuePair> keyValuePairs = mdiResponse.getKeyValuePairs();
		List<com.smartdocs.socr.preview.dto.Table> tables = mdiResponse.getTables();
		
		Map<String, String> hashMap = new HashMap<>();
		for (com.smartdocs.socr.preview.dto.KeyValuePair keyValuePair : keyValuePairs) {
			hashMap.put(keyValuePair.getKey().getContent(), keyValuePair.getValue().getContent());
		}
		String result = "";

		try {
			System.setProperty("polyglot.engine.WarnInterpreterOnly", "false");
			try (Context context = Context.newBuilder("js").option("engine.WarnInterpreterOnly", "false")
					.allowAllAccess(true).build()) {
				
				context.eval("js", rule.getScriptValue());
				
				Set<String> members = context.getBindings("js").getMemberKeys();
				String functionName = "";
				Value value = null;

				for (String member : members) {
					value = context.getBindings("js").getMember(member);
					if (value.canExecute()) {
						functionName = member;
					}

				}

				Value function = context.getBindings("js").getMember(functionName);
				Value jsFieldMap = context.eval("js", "({})");
				hashMap.forEach(jsFieldMap::putMember);
				Value jsResult = function.execute(jsFieldMap,tables);
				result =  jsResult.isNull() ? null : jsResult.asString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public String executeHeaderFieldsScriptRules(MDIResponse mdiResponse, Rules rule) {
		List<KeyValuePair> keyValuePairs = mdiResponse.getKeyValuePairs();
		String vendorName = "";
		String vendorAddressRecipient = "";
		List<DocumentDto> documents = mdiResponse.getDocuments();
		for (DocumentDto dto : documents) {
			Fields fields = dto.getFields();
			if (fields.getVendorAddressRecipient() != null && fields.getVendorAddressRecipient().getContent() != null) {
				vendorAddressRecipient = fields.getVendorAddressRecipient().getContent();
			}
			if (fields.getVendorName() != null && fields.getVendorName().getContent() != null) {
				vendorName = fields.getVendorName().getContent();
			}
		}
		Map<String, String> hashMap = new HashMap<>();
		for (KeyValuePair keyValuePair : keyValuePairs) {
			hashMap.put(keyValuePair.getKey().getContent(), keyValuePair.getValue().getContent());
		}
		String result = "";

		try {
			System.setProperty("polyglot.engine.WarnInterpreterOnly", "false");
			try (Context context = Context.newBuilder("js").option("engine.WarnInterpreterOnly", "false")
					.allowAllAccess(true).build()) {

				context.eval("js", rule.getScriptValue());

				Set<String> members = context.getBindings("js").getMemberKeys();
				String functionName = "";
				Value value = null;

				for (String member : members) {
					value = context.getBindings("js").getMember(member);
					if (value.canExecute()) {
						functionName = member;
					}

				}

				Value function = context.getBindings("js").getMember(functionName);
				Value jsFieldMap = context.eval("js", "({})");
				hashMap.forEach(jsFieldMap::putMember);
				Value jsResult = function.execute(jsFieldMap,vendorName, vendorAddressRecipient);
				result =  jsResult.isNull() ? null : jsResult.asString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public String executeHeaderFieldsScriptRules(MdiResponsePreview mdiResponsePreview, Rules rule) {
		List<com.smartdocs.socr.preview.dto.KeyValuePair> keyValuePairs = mdiResponsePreview.getKeyValuePairs();
		String vendorName = "";
		String vendorAddressRecipient = "";
		List<com.smartdocs.socr.preview.dto.DocumentDto> documents = mdiResponsePreview.getDocuments();
		for (com.smartdocs.socr.preview.dto.DocumentDto dto : documents) {
			com.smartdocs.socr.preview.dto.Fields fields = dto.getFields();
			if (fields.getVendorAddressRecipient() != null && fields.getVendorAddressRecipient().getContent() != null) {
				vendorAddressRecipient = fields.getVendorAddressRecipient().getContent();
			}
			if (fields.getVendorName() != null && fields.getVendorName().getContent() != null) {
				vendorName = fields.getVendorName().getContent();
			}
		}

		Map<String, String> hashMap = new HashMap<>();
		for (com.smartdocs.socr.preview.dto.KeyValuePair keyValuePair : keyValuePairs) {
			hashMap.put(keyValuePair.getKey().getContent(), keyValuePair.getValue().getContent());
		}
		String result = "";

		try {
			System.setProperty("polyglot.engine.WarnInterpreterOnly", "false");
			try (Context context = Context.newBuilder("js").option("engine.WarnInterpreterOnly", "false")
					.allowAllAccess(true).build()) {

				context.eval("js", rule.getScriptValue());

				Set<String> members = context.getBindings("js").getMemberKeys();
				String functionName = "";
				Value value = null;

				for (String member : members) {
					value = context.getBindings("js").getMember(member);
					if (value.canExecute()) {
						functionName = member;
					}

				}

				Value function = context.getBindings("js").getMember(functionName);
				Value jsFieldMap = context.eval("js", "({})");
				hashMap.forEach(jsFieldMap::putMember);
				Value jsResult = function.execute(jsFieldMap,vendorName, vendorAddressRecipient);
				result =  jsResult.isNull() ? null : jsResult.asString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
}
