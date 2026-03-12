package com.mfa.service;

import org.springframework.stereotype.Service;
import com.mfa.model.*;
import com.mfa.repository.*;

import jakarta.transaction.Transactional;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import com.mfa.exception.ResourceNotFoundException;
@Service
public class IssueService {

    private final IssueRepository issueRepository;

   
    public IssueService(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

   
    public Issue createIssue(Issue issue) {
        return issueRepository.save(issue);
    }


    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

  
    public Issue getIssueById(Long id) {
        return issueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Issue not found"));
    }

@Transactional
    public void deleteIssue(Long id) {
	Issue issue =issueRepository.findById(id)
			.orElseThrow(()-> new RuntimeException("issue not found"));
        issueRepository.deleteById(id);
        for (Attachment attachment :issue.getAttachments()) {
        	Path path =Paths.get(attachment.getFilePath());
        	try {
        		Files.deleteIfExists(path);
        	}catch (IOException e) {
        		System.out.println("Deleting file: " + attachment.getFilePath());
        		throw new RuntimeException("Failed to delete file :"+attachment.getFileName());
        	}
        }
        
        issueRepository.delete(issue);
        
        
        
        
    }
    public Issue updateIssue(Long id, Issue updatedIssue) {

        Issue existingIssue = issueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found with id: " + id));

        existingIssue.setTitle(updatedIssue.getTitle());
        existingIssue.setDescription(updatedIssue.getDescription());
        existingIssue.setStatus(updatedIssue.getStatus());
        existingIssue.setPriority(updatedIssue.getPriority());

        return issueRepository.save(existingIssue);
    }
}
