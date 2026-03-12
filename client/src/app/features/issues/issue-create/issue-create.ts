import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { IssueService } from '../../../services/issue';
import { Router } from '@angular/router';

@Component({
  selector: 'app-issue-create',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './issue-create.html'
})
export class IssueCreate {

  issue = {
    title: '',
    description: '',
    priority: '',
    status: ''
  };

  constructor(
    private issueService: IssueService,
    private router: Router
  ) {}
  createIssue(form: any) {

  if (form.invalid) {
    return;
  }

  this.issueService.createIssue(this.issue).subscribe({

    next: () => {

      alert("Issue created successfully");

      this.router.navigate(['/issues']);

    },

    error: () => {

      alert("Error creating issue");

    }

  });

}

 
}