package com.va.week10;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class WebUserService {

	private final WebUserRepository webUserRepository;

	public WebUserService(WebUserRepository webUserRepository) {
		this.webUserRepository = webUserRepository;
	}

	public List<WebUser> findAll() {
		return webUserRepository.findAll();
	}

	public WebUser save(WebUser webUser) {
		return webUserRepository.save(webUser);
	}
}
