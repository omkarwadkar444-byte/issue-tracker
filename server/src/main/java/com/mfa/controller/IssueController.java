package com.mfa.controller;
import com.mfa.model.Attachment;
import com.mfa.model.Issue;
import com.mfa.service.IssueService;
import com.mfa.service.AttachmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

	private final IssueService issueService;
	private final AttachmentService attachmentService;
	public IssueController(IssueService issueService, AttachmentService attachmentService) {
		this.issueService=issueService;
		this.attachmentService=attachmentService;
	}
	@PostMapping
	public Issue createIssue(@RequestBody Issue issue) {
		return issueService.createIssue(issue);
	}
	@GetMapping
	public List<Issue> getAllIssues(){
		return issueService.getAllIssues();
	}
	@GetMapping("/{id}")
	public Issue getIssueById(@PathVariable Long id) {
		return issueService.getIssueById(id);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteIssue(@PathVariable Long id) {
	    issueService.deleteIssue(id);
	    return ResponseEntity.ok("Issue deleted successfully");
	}
	@PutMapping("/{id}")
	public Issue updateIssue(@PathVariable Long id, @RequestBody Issue issue) {
	    return issueService.updateIssue(id, issue);
	}
	@PostMapping("/{id}/attachments")
	public ResponseEntity<List<Attachment>> uploadAttachments(
	        @PathVariable Long id,
	        @RequestParam("files") List<MultipartFile> files) {

	    List<Attachment> uploaded = attachmentService.uploadFiles(id, files);
	    return ResponseEntity.status(201).body(uploaded);
	}

	@GetMapping("/{id}/attachments")
	public List<Attachment> listAttachments(@PathVariable Long id) {
	    return attachmentService.getAttachmentsByIssue(id);
	}
	}

