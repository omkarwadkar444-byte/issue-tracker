import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { IssueService } from '../../../services/issue';

@Component({
  selector: 'app-issue-edit',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './issue-edit.html'
})
export class IssueEdit implements OnInit {

  issue: any = {
    title: '',
    description: '',
    priority: '',
    status: ''
  };

  id!: number;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private issueService: IssueService
  ) {}

  ngOnInit(): void {

    const idParam = this.route.snapshot.paramMap.get('id');

    if (idParam) {
      this.id = Number(idParam);

      this.issueService.getIssueById(this.id).subscribe(data => {
        this.issue = data;
      });
    }
  }

  updateIssue() {
    this.issueService.updateIssue(this.id, this.issue).subscribe(() => {
      alert("Issue Updated Successfully");
      this.router.navigate(['/issues']);
    });
  }

}