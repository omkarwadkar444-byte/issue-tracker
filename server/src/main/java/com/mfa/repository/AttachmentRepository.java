package com.mfa.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mfa.model.Attachment;
public interface AttachmentRepository extends JpaRepository<Attachment,Long> {
	
List<Attachment>findByIssueId(Long issueId);
}
