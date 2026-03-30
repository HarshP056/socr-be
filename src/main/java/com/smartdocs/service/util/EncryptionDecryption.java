package com.smartdocs.service.util;

import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class EncryptionDecryption {

	private static String encryptionSecret;
	
	private static SecretKeySpec secretKey;
	private static final String UTF_8 = "UTF-8";
	
	@Value("${encryption.secret}")
	public void setEncryptionSecret(String encryptionSecret) {
		EncryptionDecryption.encryptionSecret = encryptionSecret;
	}
	
	public static void setKey(String myKey) {
		byte[] key;
		MessageDigest sha = null;
		try {
			key = myKey.getBytes(UTF_8);
			sha = MessageDigest.getInstance("SHA-1");
			key = sha.digest(key);
			key = Arrays.copyOf(key, 16);
			secretKey = new SecretKeySpec(key, "AES");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static String encrypt(String strToEncrypt) {
		try {
			setKey(encryptionSecret);
			Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
			cipher.init(Cipher.ENCRYPT_MODE, secretKey);
			return Base64.getEncoder().encodeToString(cipher.doFinal(strToEncrypt.getBytes(UTF_8)));
		} catch (Exception e) {
			log.error("Error while encrypting: " + e.toString());
		}
		return null;
	}

	public static String decrypt(final String strToDecrypt) {
		try {
			setKey(encryptionSecret);
			Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5PADDING");
			cipher.init(Cipher.DECRYPT_MODE, secretKey);
			return new String(cipher.doFinal(Base64.getDecoder().decode(strToDecrypt)));
		} catch (Exception e) {
			log.error("Error while encrypting: " + e.toString());
		}
		return null;
	}
}
