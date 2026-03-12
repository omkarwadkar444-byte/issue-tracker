import { Component } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
@Component({
  selector: 'app-root',
  standalone:true,
  imports: [RouterOutlet,RouterLink,FormsModule],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App {
   issueId!: number;

  constructor(private router: Router) {}

  findIssue() {

  if (!this.issueId) {
    alert("Please enter an Issue ID");
    return;
  }

  this.router.navigate(['/issues', this.issueId]);

}

  }

  

