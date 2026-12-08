package com.example.samuraitravel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.samuraitravel.entity.User;
import com.example.samuraitravel.entity.VerificationToken;
import com.example.samuraitravel.repository.VerificationTokenRepository;

@Service
public class VerificationTokenService {
	private final VerificationTokenRepository vTR;
	
	public VerificationTokenService(VerificationTokenRepository vTR) {
		this.vTR = vTR;
	}
	
	@Transactional
	public void create(User user, String token) {
		VerificationToken vT = new VerificationToken();
		vT.setUser(user);
		vT.setToken(token);
		vTR.save(vT);
	}
	
	// トークンの文字列で検索した結果を返す
	public VerificationToken getVerificationToken(String token) {
		return vTR.findByToken(token);
	}
}
