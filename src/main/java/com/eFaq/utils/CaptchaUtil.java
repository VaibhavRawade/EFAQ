package com.eFaq.utils;

import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.imageio.ImageIO;

import org.springframework.stereotype.Service;

@Service
public class CaptchaUtil {

	public BufferedImage resizeImage(BufferedImage originalImage, int width, int height) {
		int type = originalImage.getType() == 0 ? BufferedImage.TYPE_INT_RGB : originalImage.getType();
		BufferedImage resizedImage = new BufferedImage(width, height, type);
		Graphics2D g = resizedImage.createGraphics();
		g.drawImage(originalImage, 0, 0, width, height, null);
		g.dispose();
		return resizedImage;
	}

	public String encodeImageToBase64(BufferedImage image) {
		try {
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			ImageIO.write(image, "jpg", baos);
			byte[] bytes = baos.toByteArray();
			return "data:image/jpeg;base64," + java.util.Base64.getEncoder().encodeToString(bytes);
		} catch (IOException e) {
			e.printStackTrace();
			return "";
		}
	}

	/*public String generateCaptchaText() {
		Random random = new Random();
		int captchaLength = 6;
		StringBuilder captchaText = new StringBuilder();
		for (int i = 0; i < captchaLength; i++) {
			captchaText.append((char) (random.nextInt(26) + 'A'));
			captchaText.append(' ');
		}
		return captchaText.toString().trim();
	}*/
	 /*public String generateCaptchaText() {
	        Random random = new Random();
	        int captchaLength = 6;
	        StringBuilder captchaText = new StringBuilder();
	        String charSet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	        
	        for (int i = 0; i < captchaLength; i++) {
	            int randomIndex = random.nextInt(charSet.length());
	            captchaText.append(charSet.charAt(randomIndex));
	            captchaText.append(' ');
	        }
	        
	        return captchaText.toString().trim();
	    }*/
	 public String generateCaptchaText() {
	        SecureRandom random = new SecureRandom();
	        int captchaLength = 6;
	        StringBuilder captchaText = new StringBuilder();
	        String upperCaseSet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	        String lowerCaseSet = "abcdefghijklmnopqrstuvwxyz";
	        String numberSet = "0123456789";
	        String combinedSet = upperCaseSet + lowerCaseSet + numberSet;

	        // Ensure at least one character from each required set is included
	        captchaText.append(upperCaseSet.charAt(random.nextInt(upperCaseSet.length())));
	        captchaText.append(lowerCaseSet.charAt(random.nextInt(lowerCaseSet.length())));
	        captchaText.append(numberSet.charAt(random.nextInt(numberSet.length())));

	        // Fill the remaining slots randomly
	        for (int i = 3; i < captchaLength; i++) {
	            captchaText.append(combinedSet.charAt(random.nextInt(combinedSet.length())));
	        }

	        // Convert to a List of characters and shuffle to avoid predictable pattern
	        List<Character> captchaChars = new ArrayList<>();
	        for (int i = 0; i < captchaText.length(); i++) {
	            captchaChars.add(captchaText.charAt(i));
	        }
	        Collections.shuffle(captchaChars, random);

	        // Convert back to a String and return
	        StringBuilder finalCaptchaText = new StringBuilder();
	        for (char ch : captchaChars) {
	            finalCaptchaText.append(ch);
	            finalCaptchaText.append(' ');
	        }

	        return finalCaptchaText.toString();
	    }
	public BufferedImage generateCaptchaImage(String captchaText) {
		int width = 240;
		int height = 70;

		BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
		Graphics2D g = image.createGraphics();

		g.setColor(java.awt.Color.WHITE);
		g.fillRect(0, 0, width, height);

		Font font = new Font("Arial", Font.PLAIN, 36);
		g.setFont(font);

		g.setColor(java.awt.Color.BLACK);

		g.drawString(captchaText, 10, 40);

		g.dispose();

		return image;
	}
}
