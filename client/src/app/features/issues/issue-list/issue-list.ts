import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { IssueService,Issue } from '../../../services/issue';
import { RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-issue-list',
  standalone: true,
  imports: [CommonModule, RouterLink,FormsModule],
  templateUrl: './issue-list.html'
})
export class IssueList implements OnInit {

  issues: any[] = [];
filteredIssues: any[] = [];
searchText: string = '';
statusFilter: string = 'ALL';
priorityFilter: string = 'ALL';
sortOrder: string = 'newest';


  constructor(private issueService: IssueService) {}

  ngOnInit(): void {

  console.log("Issue Details Loaded");
    this.loadIssues();
  }

  loadIssues() {
  this.issueService.getIssues().subscribe(data => {
    this.issues = data;
    this.filteredIssues = data;
  });
}
  deleteIssue(id: number) {

  if(confirm("Delete this issue?")) {

    this.issueService.deleteIssue(id).subscribe(() => {

      this.issues = this.issues.filter(issue => issue.id !== id);

      alert("Issue deleted successfully");

    });

  }

}
applyFilters() {

  this.filteredIssues = this.issues.filter(issue => {

    const matchesSearch =
      issue.title.toLowerCase().includes(this.searchText.toLowerCase());

    const matchesStatus =
      this.statusFilter === 'ALL' || issue.status === this.statusFilter;

    const matchesPriority =
      this.priorityFilter === 'ALL' || issue.priority === this.priorityFilter;

    return matchesSearch && matchesStatus && matchesPriority;

  });

  this.sortByDate();

}
sortByDate() {

  this.filteredIssues.sort((a,b)=>{

    const dateA = new Date(a.createdAt).getTime();
    const dateB = new Date(b.createdAt).getTime();

    if(this.sortOrder === 'newest'){
      return dateB - dateA;
    }else{
      return dateA - dateB;
    }

  });

}

  
}