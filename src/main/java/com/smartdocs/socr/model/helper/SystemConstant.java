package com.smartdocs.socr.model.helper;

import java.util.stream.Stream;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum SystemConstant {
	
	
	OPEN_API_CONFIG("OpenApiConfig"),
	SMART_STORE_CONFIG("SmartStoreConfig");
	
	private final String value;
	
	public static SystemConstant getValue(String value) {
          return Stream.of(SystemConstant.values())
                  .filter(v -> v.getValue().equals(value))
                  .findFirst()
                  .orElseThrow(() -> new IllegalArgumentException("Unsupported system default: " + value));
      }

}
