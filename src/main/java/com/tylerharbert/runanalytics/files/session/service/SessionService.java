package com.tylerharbert.runanalytics.files.session.service;

import org.springframework.stereotype.Service;

import com.tylerharbert.runanalytics.files.session.repository.SessionRepository;
import com.tylerharbert.runanalytics.files.session.model.Session;

import java.util.Optional;
import java.util.List;

@Service
public class SessionService {

	private final SessionRepository sessionRepository;

	public SessionService(SessionRepository sessionRepository) {
		this.sessionRepository = sessionRepository;
	}

	public Session save(Session session) {
		return this.sessionRepository.save(session);
	}

	public List<Session> saveAll(List<Session> sessions) {
		return this.sessionRepository.saveAll(sessions);
	}

	public Optional<Session> findById(Long sessionId) {
		return this.sessionRepository.findById(sessionId);
	}
}
