package com.smartdocs.socr.services;

import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.smartdocs.constant.SOCRConstants;
import com.smartdocs.socr.model.MDIResponse;
import com.smartdocs.socr.model.MdiResponsePreview;
import com.smartdocs.socr.model.Rules;
import com.smartdocs.socr.model.SOCRResponse;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.model.helper.RuleItems;
import com.smartdocs.socr.model.helper.SOCRResponseField;


@Component
public class RuleEngineService {
	
	@Autowired
	private JSEngineService jsEngineService;

	public String execute(Rules rule, SOCRResponseField field, SOCRResponse socrResponse, MDIResponse mdiResponse, MdiResponsePreview mdiResponsePreview, OCRProjectFieldMapping ocrProjectFieldMapping) {
		String fieldValue = field.getValue();

		if (fieldValue == null) {
			fieldValue = "";
		}
		return processRule(rule, fieldValue, field,socrResponse,mdiResponse,mdiResponsePreview,ocrProjectFieldMapping);
	}

	private String processRule(Rules rule, String fieldValue, SOCRResponseField field, SOCRResponse socrResponse, MDIResponse mdiResponse, MdiResponsePreview mdiResponsePreview, OCRProjectFieldMapping ocrProjectFieldMapping) {
		switch (rule.getType()) {
		case SOCRConstants.RULE_TYPE_REMOVE_SPECIAL_CHAR:
			return removeSpecialChar(field, fieldValue, rule);
		case SOCRConstants.RULE_TYPE_REPLACE_TEXT:
			return replaceText(field, fieldValue, rule);
		case SOCRConstants.RULE_TYPE_REGEX:
			return regex(fieldValue, rule);
		case SOCRConstants.RULE_TYPE_CHARACTER_OR_DIGIT:
			return characterOrDigit(fieldValue, rule);
		case SOCRConstants.RULE_TYPE_SCRIPT:

			if (ocrProjectFieldMapping != null && ocrProjectFieldMapping.getCategory().equals("L")) {
				if (mdiResponse != null) {

					return jsEngineService.executeLineItemScriptRules(mdiResponse, rule);
				} else if (mdiResponsePreview != null) {
					return jsEngineService.executeLineItemScriptRules(mdiResponsePreview, rule);
				}
			}else if(ocrProjectFieldMapping != null && ocrProjectFieldMapping.getCategory().equals("H") && rule.isKeyValueEnabled()){
				if (mdiResponse != null) {
					return jsEngineService.executeHeaderFieldsScriptRules(mdiResponse, rule);
				} else if (mdiResponsePreview != null) {
					return jsEngineService.executeHeaderFieldsScriptRules(mdiResponsePreview, rule);
				}
			}

			return executeCommonScriptRule(socrResponse, rule);
		default:
			return fieldValue;
		}
	}

	   public String executeCommonScriptRule(SOCRResponse socrResponse, Rules rule) {
	        String result = null;

	        try {
	            System.setProperty("polyglot.engine.WarnInterpreterOnly", "false");
	            try (Context context = Context.newBuilder("js")
	                    .option("engine.WarnInterpreterOnly", "false")
	                    .allowAllAccess(true)
	                    .build()) {

	                context.eval("js", rule.getScriptValue());

	                Set<String> members = context.getBindings("js").getMemberKeys();
	                String functionName = "";
	                Value value = null;

	                for (String member : members) {
	                    value = context.getBindings("js").getMember(member);
	                    if (value.canExecute()) {
	                        functionName = member;
	                        break; 
	                    }
	                }

	                Value jsFieldArray = context.eval("js", "[]"); 

	                for (SOCRResponseField headerField : socrResponse.getHeaderFields()) {
	                    Value jsField = context.eval("js", "({})"); 
	                    jsField.putMember("name", headerField.getName());
	                    jsField.putMember("value", headerField.getValue());
	                    jsField.putMember("originalValue", headerField.getOriginalValue());
	                    jsField.putMember("valueList", headerField.getValueList()); 
	                    jsField.putMember("type", headerField.getType());
	                    jsField.putMember("skeyField", headerField.getSkeyField());

	                    jsFieldArray.setArrayElement(jsFieldArray.getArraySize(), jsField);
	                }

	                Value function = context.getBindings("js").getMember(functionName);
	                Value jsResult = function.execute(jsFieldArray);

	                result = jsResult.isNull() ? null : jsResult.asString();
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return result;
	    }
	
	private String regex(String content, Rules rule) {

		Pattern fieldPattern = Pattern.compile(rule.getRegexValue());
		Matcher matcher = fieldPattern.matcher(content);
		String result = "";
		if (matcher.find()) {
			result = matcher.group();
		}

		return result;
	}
	
	private String characterOrDigit(String content, Rules rule) {
	    if (content == null) {
	        return "";
	    }

	    StringBuilder result = new StringBuilder();
	    String limitType = rule.getLimitCharacterOrDigit();

	    if (limitType.equalsIgnoreCase("Characters")) {
	        for (char c : content.toCharArray()) {
	            if (Character.isLetter(c)) {
	                result.append(c);
	            }
	        }
	        result = new StringBuilder(adjustStringLength(result.toString(), rule.getLimit(), ' '));

	    } else if (limitType.equalsIgnoreCase("Digits")) {
	        for (char c : content.toCharArray()) {
	            if (Character.isDigit(c)) {
	                result.append(c);
	            }
	        }
	        result = new StringBuilder(adjustStringLength(result.toString(), rule.getLimit(), ' '));

	    } else if (limitType.equalsIgnoreCase("Amount")) {
	        result = new StringBuilder(processAmount(content, rule.getIntegerLimit(), rule.getDecimalLimit()));
	    }

	    return result.toString();
	}

	private String replaceText(SOCRResponseField field, String content, Rules rule) {
		for (RuleItems item : rule.getItems()) {
			switch (item.getMatch()) {
			case SOCRConstants.RULE_TYPE_RC_FUZZY:
				content = replaceFuzzy(content, item);
				break;
			case SOCRConstants.RULE_TYPE_RC_EXACT:
				content = replaceExact(content, item);
				break;
			}
		}
		return content;
	}

	private String removeSpecialChar(SOCRResponseField field, String content, Rules rule) {
		for (RuleItems item : rule.getItems()) {
			content = processRuleItem(content, item);
		}
		return content;
	}

	private String processAmount(String content, int intLimit, int decimalLimit) {
		try {
			String resultString = content.replaceAll("[^a-zA-Z0-9.]", "");
			String[] amount = resultString.split("\\.");
			String intAmt = amount[0].substring(0, Math.min(intLimit, amount[0].length()));
			String floatAmt = amount[1].substring(0, Math.min(decimalLimit, amount[1].length()));
			return intAmt + "." + floatAmt;
		} catch (ArrayIndexOutOfBoundsException e) {
			e.getMessage();
		}
		return "";
	}

	private String adjustStringLength(String original, int desiredLength, char padChar) {
		if (original.length() >= desiredLength) {
			return original.substring(0, desiredLength);
		} else {
			StringBuilder paddedString = new StringBuilder(original);
			while (paddedString.length() < desiredLength) {
				paddedString.append(padChar);
			}
			return paddedString.toString();
		}
	}

	private String replaceExact(String content, RuleItems item) {
		return content.replaceFirst(item.getReplaceText(), item.getWithText());
	}
	
	private String replaceFuzzy(String content, RuleItems item) {
	    String[] words = content.split(" ");
	    String closestMatch = getClosestMatch(words, item.getReplaceText());
	    
	    if (calculateSimilarityPercentage(closestMatch, item.getReplaceText()) >= 80) {
	        return content.replace(closestMatch, item.getWithText());
	    }
	    
	    return content;
	}

	private String getClosestMatch(String[] words, String target) {
	    int minDistance = Integer.MAX_VALUE;
	    String closestWord = "";
	    
	    for (String word : words) {
	        int distance = calculateLevenshteinDistance(word, target);
	        if (distance < minDistance) {
	            minDistance = distance;
	            closestWord = word;
	        }
	    }
	    
	    return closestWord;
	}

	private double calculateSimilarityPercentage(String source, String target) {
	    int distance = calculateLevenshteinDistance(source, target);
	    int maxLength = Math.max(source.length(), target.length());
	    
	    return (1 - ((double) distance / maxLength)) * 100;
	}

	private int calculateLevenshteinDistance(String source, String target) {
	    int[][] distanceMatrix = new int[source.length() + 1][target.length() + 1];
	    
	    for (int i = 0; i <= source.length(); i++) {
	        for (int j = 0; j <= target.length(); j++) {
	            if (i == 0) {
	                distanceMatrix[i][j] = j;  // First row: distance from empty string to target
	            } else if (j == 0) {
	                distanceMatrix[i][j] = i;  // First column: distance from empty string to source
	            } else {
	                int cost = source.charAt(i - 1) == target.charAt(j - 1) ? 0 : 1;
	                distanceMatrix[i][j] = Math.min(
	                        Math.min(distanceMatrix[i - 1][j] + 1, distanceMatrix[i][j - 1] + 1), 
	                        distanceMatrix[i - 1][j - 1] + cost);
	            }
	        }
	    }
	    
	    return distanceMatrix[source.length()][target.length()];
	}


	private String processRuleItem(String content, RuleItems item) {
		switch (item.getWhere()) {
		case SOCRConstants.RULE_TYPE_RC_PREFIX:
			return removePrefix(content, item);
		case SOCRConstants.RULE_TYPE_RC_SUFFIX:
			return removeSuffix(content, item);
		case SOCRConstants.RULE_TYPE_RC_PREFIX_SUFFIX:
			content = removePrefix(content, item);
			return removeSuffix(content, item);
		case SOCRConstants.RULE_TYPE_RC_WHOLE_TEXT:
			return removeWholeText(content, item);
		default:
			return content;
		}
	}

	private String removePrefix(String content, RuleItems item) {
		String replaceCharacter = item.getReplaceCharacter();
		if (content.startsWith(replaceCharacter)) {
			String withCharacter = (item.getWith() == null) ? "" : item.getWith();

			String replacement = Matcher.quoteReplacement(withCharacter);

			return content.replaceFirst(Pattern.quote(replaceCharacter), replacement);
		}
		return content;
	}

	private String removeSuffix(String content, RuleItems item) {
		String replaceCharacter = item.getReplaceCharacter();
		if (content.endsWith(replaceCharacter)) {
			String withCharacter = (item.getWith() == null) ? "" : item.getWith();

			String replacement = Matcher.quoteReplacement(withCharacter);

			return content.replaceFirst(Pattern.quote(replaceCharacter) + "$", replacement);
		}
		return content;
	}

	public String removeWholeText(String content, RuleItems item) {
		if(content == null) {
			return "";
		}
		if (item.getWithText() == null || item.getWithText().isEmpty()) {
			return content.replace(item.getReplaceText(), "");
		}
		return content.replace(item.getReplaceText(), item.getWithText());
	}

}
