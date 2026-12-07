package com.example.samuraitravel.event;

import java.util.UUID;

import org.springframework.context.event.EventListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import com.example.samuraitravel.entity.User;
import com.example.samuraitravel.service.VerificationTokenService;

@Component
public class SignupEventListener {
	private final VerificationTokenService vTS;
	private final JavaMailSender jMS;
	
	public SignupEventListener(VerificationTokenService vTS, JavaMailSender jMS) {
		this.vTS = vTS;
		this.jMS = jMS;
	}
	
	@EventListener
	private void onSignupEvent(SignupEvent signupEvent) {
		User user = signupEvent.getUser();
		String token = UUID.randomUUID().toString();
		vTS.create(user, token);
		String recipientAddress = user.getEmail();
		String subject = "メール認証";
		String confirmationUrl = signupEvent.getRequestUrl() + "/verify?token=" + token;
		String message = "以下のリンクをクリックして会員登録を完了してください。";
		
		SimpleMailMessage sMM = new SimpleMailMessage();
		sMM.setTo(recipientAddress);
		sMM.setSubject(subject);
		sMM.setText(message + "\n" + confirmationUrl);
		jMS.send(sMM);
	}
}
