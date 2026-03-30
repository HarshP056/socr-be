package com.smartdocs.service.util;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.Date;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.text.DateFormat;

import com.smartdocs.model.Channels;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class GeneralUtil {
	
	private static final String SAP_TIME_ANYTD = "America/New_York";
	private static final String DATE_FORMAT_YYYYMMDD = "yyyy-MM-dd";
	
	public static final String SAP_DATE_FORMAT = "yyyyMMdd";
	public static final String SAP_DATE_TIME = "HHmmss";
	public static final String SAP_TIME_IST = "America/Los_Angeles";
	public static final String SCANNER_DATE_FORMAT="ddMMyyyy";
	public static final String SCANNER_DATE_TIME="HH:mm";

	public static Pageable getSortPageRequest(String orderBy, int pageIndex, int size) {
		Pageable pageable = null;
		if (orderBy != null) {
			if (!orderBy.startsWith("-")) {
				pageable = PageRequest.of(pageIndex, size, Direction.ASC, orderBy);
			} else {
				orderBy = orderBy.replace("-", "");
				pageable = PageRequest.of(pageIndex, size, Direction.DESC, orderBy);
			}
		} else {
			pageable = PageRequest.of(pageIndex, size);
		}

		return pageable;
	}
	
	public static String base64Encode(String plainText) {
		return Base64.getEncoder().encodeToString(plainText.getBytes());
	}
	public static boolean isValidPassword(String password) {
		if (password.length() < 8 || password.length() > 20) {
			return false;
		}
		if (!password.matches(".*[A-Z].*") || !password.matches(".*[a-z].*") || !password.matches(".*[0-9].*")
				|| !password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*")) {
			return false;
		}
		return true;
	}

	public static String base64Decode(String encodedText) {
		return new String(Base64.getDecoder().decode(encodedText)); 
	}

	 public static String regexMatchCaseInsencitive(String regex,String in) {
		 	String output=null;
	        if(StringUtils.isNotBlank(regex) && StringUtils.isNotBlank(in))  {
	        	 
	 	        Matcher m1 = Pattern.compile(regex, Pattern.CASE_INSENSITIVE).matcher(in);
	 	        	while (m1.find()) {
	 	        		output=m1.group();
	 	        	}
	        }
	        return output;
	    }

	 public static String regexMatch(String regex,String in) {
		 	String output=null;
	        if(StringUtils.isNotBlank(regex) && StringUtils.isNotBlank(in))  {
	        	 
	 	        Matcher m1 = Pattern.compile(regex).matcher(in);
	 	        while (m1.find()) {
	 	        	output=m1.group();
	 	          
	 	        }
	        }
	        return output;
	 }
	 
		public static ZonedDateTime getFromDate(String fromDateStr, String clientTz) {
			ZonedDateTime fromdt = null;
			if (fromDateStr != null && !StringUtils.isBlank(fromDateStr)) {
				try {
					Date date = new SimpleDateFormat(DATE_FORMAT_YYYYMMDD).parse(fromDateStr);
					fromdt = date.toInstant().atZone(getZoneId(clientTz));
				} catch (Exception ex) {
					log.error("getFromDate Ex {}", ex.getMessage());
				}
			}
			return fromdt;
		}
		
		private static ZoneId getZoneId(String clientTz) {
			ZoneId clientZonedId;
			if (clientTz != null) {
				clientZonedId = ZoneId.of(clientTz);
			} else {
				clientZonedId = ZoneId.of(SAP_TIME_ANYTD);
			}
			return clientZonedId;
		}
		
		public static ZonedDateTime getToDate(String toDateStr, String clientTz) {
			ZonedDateTime todt = null;
			if (toDateStr != null && !StringUtils.isBlank(toDateStr)) {
				try {
					Date todate = new SimpleDateFormat(DATE_FORMAT_YYYYMMDD).parse(toDateStr);
					todt = todate.toInstant().atZone(getZoneId(clientTz)).plusDays(1);
				} catch (Exception ex) {
					log.error("getToDate Exception: {}", ex.getMessage());
				}
			}
			return todt;
		}
	 
		public static final String dateFormatter(ZonedDateTime date) {
			if (date == null)
				return "";
			else {
				try {

					DateTimeFormatter formatter = DateTimeFormatter.ofPattern(SAP_DATE_FORMAT); // new One
					return date.withZoneSameInstant(ZoneId.of(SAP_TIME_ANYTD)).format(formatter);
				} catch (Exception ex) {
					ex.printStackTrace();
					log.info("Error while formating zone date.");
					return "";
				}
			}

		}

		public static final String timeFormatter(ZonedDateTime date) {
			if (date == null)
				return "";
			else {

				try {

					DateTimeFormatter formatter = DateTimeFormatter.ofPattern(SAP_DATE_TIME); // new One
					return date.withZoneSameInstant(ZoneId.of(SAP_TIME_ANYTD)).format(formatter);

				} catch (Exception ex) {
					log.info("Error while formating zone date..");
					return "";
				}
			}

		}
		
		public static final String dateFormatterWithoutZone(ZonedDateTime date) {
			if (date == null)
				return "";
			else {
				try {
					final ZoneId systemDefault = TimeZone.getTimeZone(SAP_TIME_IST).toZoneId();
					DateTimeFormatter formatter = DateTimeFormatter.ofPattern(SAP_DATE_FORMAT); // new One
					return date.withZoneSameInstant(systemDefault).format(formatter);
				} catch (Exception ex) {
					ex.printStackTrace();
					log.info("Error while formating zone date.");
					return "";
				}
			}

		}
		
		public static ZonedDateTime formatStringDatetoZoneDate(String date,String format, Channels channel) {
			 try {
					if (date != null) {
						if(date.trim().equals("")) {
							return null;
						}
						else {
							date = date + " 08:00:00";
							format = format + " HH:mm:ss";
							DateFormat df = new SimpleDateFormat(format);
							final ZoneId systemDefault =TimeZone.getTimeZone(channel.getTimeZone()).toZoneId();
							ZonedDateTime date1= ZonedDateTime.ofInstant(df.parse(date).toInstant(), systemDefault);
							date1 = date1.withHour(8).withMinute(0);
							return date1;
						}
					
					} else
						return null;
				} catch (Exception ex) {
					return null;
				}
		 
		    
	}

		public static String formatDateFromFormatedStringtoSAPCompaitable(String dateStr) {
			try {
				SimpleDateFormat from = new SimpleDateFormat("yyyy-MM-dd");
				SimpleDateFormat to = new SimpleDateFormat(SAP_DATE_FORMAT);
				Date date = from.parse(dateStr);
				return to.format(date);

			} catch (Exception ex) {
				return "";
			}
		}

		public static ZonedDateTime longSAPStringtoZonedDateTimeEDT(String date,String time) {
			if(time==null || time.equals("")) {
				return  longSAPStringtoZonedDateTime(date);
			 }
			 else {
				 try {
						if (date != null) {
							if(date.trim().equals("") || date.contains("000000")) {
								return null;
							}
							else {
								DateFormat df = new SimpleDateFormat(SAP_DATE_FORMAT+" "+SAP_DATE_TIME);
								final ZoneId systemDefault =TimeZone.getTimeZone(SAP_TIME_ANYTD).toZoneId(); 
								return ZonedDateTime.ofInstant(df.parse(date+" "+time).toInstant(), systemDefault);
							}
						
						} else
							return null;
					} catch (Exception ex) {
						return null;
					}
			 }
		}
		
		public static ZonedDateTime longSAPStringtoZonedDateTime(String date) {
			try {
				if (date != null) {
					if (date.trim().equals("") || date.contains("000000")) {
						return null;
					} else {
						DateFormat df = new SimpleDateFormat(SAP_DATE_FORMAT);
						final ZoneId systemDefault = TimeZone.getTimeZone(SAP_TIME_IST).toZoneId();
						return ZonedDateTime.ofInstant(df.parse(date).toInstant(), systemDefault);
					}
				} else
					return null;
			} catch (Exception ex) {
				return null;
			}
		}

		public static ZonedDateTime scannerStringtoZonedDateTime(String date) {
			try {
				if (date != null) {
					if (date.trim().equals("") || date.contains("000000")) {
						return null;
					} else {
						DateFormat df = new SimpleDateFormat(SCANNER_DATE_FORMAT);
						final ZoneId systemDefault = TimeZone.getTimeZone(SAP_TIME_IST).toZoneId();
						return ZonedDateTime.ofInstant(df.parse(date).toInstant(), systemDefault);
					}
				} else
					return null;
			} catch (Exception ex) {
				return null;
			}
		}

		public static ZonedDateTime scannerStringtoZonedDateTime(String date, String time) {
			if (time == null || time.equals("")) {
				return longSAPStringtoZonedDateTime(date);
			} else {
				try {
					if (date != null) {
						if (date.trim().equals("") || date.contains("000000")) {
							return null;
						} else {
							DateFormat df = new SimpleDateFormat(SCANNER_DATE_FORMAT + " " + SCANNER_DATE_TIME);
							final ZoneId systemDefault = TimeZone.getTimeZone(SAP_TIME_ANYTD).toZoneId();
							return ZonedDateTime.ofInstant(df.parse(date + " " + time).toInstant(), systemDefault);
						}
					} else
						return null;
				} catch (Exception ex) {
					return null;
				}
			}
		}
		
		public static String formatDateToString(LocalDate date, String format) {
		    if (date == null) {
		        return null;
		    }

		    try {
		        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
		        return date.format(formatter);
		    } catch (Exception ex) {
		        ex.printStackTrace();
		    }
			return null;
		}
		
		public static String formatDateToString(String date, String format) {
			try {
				if (date != null) {
					if (date.trim().equals("")) {
						return null;
					} else {
				        SimpleDateFormat sdf = new SimpleDateFormat(format);
				        sdf.parse(date);
				        return sdf.format(sdf.parse(date));
					}
				} else
					return null;
			} catch (Exception ex) {
				ex.printStackTrace();
			}
			return null;
		}
		
		
		 
}
