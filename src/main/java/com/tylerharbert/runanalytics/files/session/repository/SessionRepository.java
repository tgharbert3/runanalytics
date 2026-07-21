package com.tylerharbert.runanalytics.files.session.repository;

import com.tylerharbert.runanalytics.files.session.model.Session;

import org.springframework.data.jpa.repository.JpaRepository;

import java.lang.Long;

public interface SessionRepository extends JpaRepository<Session, Long> {
}
