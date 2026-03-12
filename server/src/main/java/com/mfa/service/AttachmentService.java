package com.mfa.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.mfa.model.Attachment;
import com.mfa.model.Issue;
import com.mfa.repository.AttachmentRepository;
import com.mfa.repository.IssueRepository;
import com.mfa.exception.ResourceNotFoundException;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class AttachmentService {

    private final AttachmentRepository attachmentRepository;
    private final IssueRepository issueRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public AttachmentService(AttachmentRepository attachmentRepository,
                             IssueRepository issueRepository) {
        this.attachmentRepository = attachmentRepository;
        this.issueRepository = issueRepository;
    }

    // ✅ Upload Files
    public List<Attachment> uploadFiles(Long issueId, List<MultipartFile> files) {

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Issue not found with id: " + issueId));

        List<Attachment> savedAttachments = new ArrayList<>();

        try {
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            for (MultipartFile file : files) {

                String uniqueFileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                Path filePath = uploadPath.resolve(uniqueFileName);

                Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                Attachment attachment = new Attachment();
                attachment.setFileName(file.getOriginalFilename());
                attachment.setFileType(file.getContentType());
                attachment.setFilePath(filePath.toString());
                attachment.setUploadedAt(LocalDateTime.now());
                attachment.setIssue(issue);

                savedAttachments.add(attachmentRepository.save(attachment));
            }

        } catch (IOException e) {
            throw new RuntimeException("File upload failed", e);
        }

        return savedAttachments;
    }

    // ✅ List Attachments
    public List<Attachment> getAttachmentsByIssue(Long issueId) {

        if (!issueRepository.existsById(issueId)) {
            throw new ResourceNotFoundException(
                    "Issue not found with id: " + issueId);
        }

        return attachmentRepository.findByIssueId(issueId);
    }

    // ✅ Download File
    public ResponseEntity<Resource> downloadFile(Long attachmentId) {

        Attachment attachment = attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Attachment not found with id: " + attachmentId));

        try {
            Path path = Paths.get(attachment.getFilePath());
            Resource resource = new UrlResource(path.toUri());

            if (!resource.exists()) {
                throw new RuntimeException("File not found on server");
            }

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + attachment.getFileName() + "\"")
                    .header(HttpHeaders.CONTENT_TYPE, attachment.getFileType())
                    .body(resource);

        } catch (Exception e) {
            throw new RuntimeException("File download failed", e);
        }
    }
}