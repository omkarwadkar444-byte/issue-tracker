import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { IssueService } from '../../../services/issue';

@Component({
  selector: 'app-issue-details',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './issue-details.html',
  styleUrls: ['./issue-details.css']
})
export class IssueDetails implements OnInit {

  issue: any = null;
  selectedFiles: File[] = [];

  constructor(
    private route: ActivatedRoute,
    private issueService: IssueService,
    private router: Router,
    private cd: ChangeDetectorRef
  ) {}

ngOnInit(): void {

  this.route.params.subscribe(params => {

    const id = Number(params['id']);

    if (id) {
      this.loadIssue(id);
    }

  });

}

  loadIssue(id: number) {

    this.issueService.getIssueById(id).subscribe({
      next: (data) => {

        this.issue = data;

      console.log("Issue loaded:", data);

     
        this.cd.detectChanges();

      },
      error: (err) => console.error(err)
    });

  }

  onFileSelected(event: any) {
    this.selectedFiles = Array.from(event.target.files);
  }

  uploadFiles() {

  if (!this.selectedFiles.length) {
    alert("Please select files first");
    return;
  }

  const formData = new FormData();

  this.selectedFiles.forEach(file => {
    formData.append("files", file);
  });

  this.issueService.uploadAttachments(this.issue.id, formData).subscribe({

    next: () => {

  alert("Upload successful");

  this.loadIssue(this.issue.id);   // reload issue

  this.selectedFiles = [];

    },

    error: () => alert("Upload failed")

  });

}

  deleteIssue(id: number) {

    if (confirm("Are you sure you want to delete this issue?")) {

      this.issueService.deleteIssue(id).subscribe({
        next: () => {
          alert("Issue deleted successfully");
          this.router.navigate(['/issues']);
        },
        error: () => alert("Delete failed")
      });

    }

  }

}