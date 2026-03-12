package com.mfa.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;
@Entity
@Table(name="attachments")
public class Attachment {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String fileName;

	    private String fileType;

	    private String filePath;

	    private LocalDateTime uploadedAt;

	    @ManyToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "issue_id", nullable = false)
		@JsonBackReference
		private Issue issue;

	    public Attachment() {
	        this.uploadedAt = LocalDateTime.now();
	    }

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getFileName() {
			return fileName;
		}

		public void setFileName(String fileName) {
			this.fileName = fileName;
		}

		public String getFileType() {
			return fileType;
		}

		public void setFileType(String fileType) {
			this.fileType = fileType;
		}

		public String getFilePath() {
			return filePath;
		}

		public void setFilePath(String filePath) {
			this.filePath = filePath;
		}

		public LocalDateTime getUploadedAt() {
			return uploadedAt;
		}

		public void setUploadedAt(LocalDateTime uploadedAt) {
			this.uploadedAt = uploadedAt;
		}

		public Issue getIssue() {
			return issue;
		}

		public void setIssue(Issue issue) {
			this.issue = issue;
		}

}
