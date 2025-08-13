package com.example.serviceImpl;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
@Service
public class EmailService {
	@Autowired
	private JavaMailSender mailSender;
	
	public void sendMime(String subject,String resetlink,String to) throws Exception {
		try {
			
			ClassPathResource classPathResource=new ClassPathResource("template/resetPassword.html");
			 Path path = classPathResource.getFile().toPath();
			 String htmlcontent = Files.readString(path, StandardCharsets.UTF_8);
			 htmlcontent= htmlcontent.replace("{{resetLink}}", resetlink);
			MimeMessage createMimeMessage = mailSender.createMimeMessage();
			MimeMessageHelper help=new MimeMessageHelper(createMimeMessage,true);
			help.setSubject(subject);
			help.setTo(to);
			help.setText(htmlcontent,true);
			mailSender.send(createMimeMessage);
		} catch (Exception e) {
			throw new RuntimeException("email not send"+e);
		}
	}
	
	public void sendLoginCredentials(String to,String password,String loginLink,String subject) {
		try {
			ClassPathResource classPathResource=new ClassPathResource("template/login.html");
			 Path path = classPathResource.getFile().toPath();
			 String htmlcontent = Files.readString(path, StandardCharsets.UTF_8);
			 htmlcontent= htmlcontent.replace("{{username}}", to);
			 htmlcontent= htmlcontent.replace("{{password}}", password);
			 htmlcontent= htmlcontent.replace("{{loginLink}}", loginLink);
			MimeMessage mimeMessage = mailSender.createMimeMessage();
			MimeMessageHelper mailMessage=new MimeMessageHelper(mimeMessage,true);
			mailMessage.setTo(to);
			mailMessage.setSubject(subject);
			mailMessage.setText(htmlcontent,true);
			mailSender.send(mimeMessage);
			
		}catch(Exception e) {
			throw new RuntimeException("email not send"+e);
		}
	}
}
