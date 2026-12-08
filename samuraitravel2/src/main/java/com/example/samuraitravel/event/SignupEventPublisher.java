package com.example.samuraitravel.event;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import com.example.samuraitravel.entity.User;

@Component
public class SignupEventPublisher {
	private final ApplicationEventPublisher aEP;
	
	public SignupEventPublisher(ApplicationEventPublisher aEP) {
		this.aEP = aEP;
	}
	
	public void publishSignupEvent(User user, String requestUrl) {
		aEP.publishEvent(new SignupEvent(this, user, requestUrl));
	}
}
