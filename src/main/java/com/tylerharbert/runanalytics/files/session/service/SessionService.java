package com.tylerharbert.runanalytics.files.session.service;

import org.springframework.stereotype.Service;

import com.tylerharbert.runanalytics.files.session.repository.SessionRepository;
import com.tylerharbert.runanalytics.files.session.model.Session;

@Service
public class SessionService {

	private SessionRepository sessionRepository;

	public SessionService(SessionRepository sessionRepository) {
		this.sessionRepository = sessionRepository;
	}

	public Session save(Session session) {
		return this.sessionRepository.save(session);
	}
}
