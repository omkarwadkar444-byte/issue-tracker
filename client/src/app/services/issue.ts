import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Issue {
  id?: number;
  title: string;
  description: string;
  status: string;
  priority: string;
  createdAt?: string;
  attachments?: any[];
}

@Injectable({
  providedIn: 'root'
})
export class IssueService {

  private apiUrl = 'http://localhost:8080/api/issues';

  constructor(private http: HttpClient) {}

  getIssues(): Observable<Issue[]> {
    return this.http.get<Issue[]>(this.apiUrl);
  }

  getIssueById(id: number): Observable<Issue> {
    return this.http.get<Issue>(`${this.apiUrl}/${id}`);
  }

  deleteIssue(id: number) {
    return this.http.delete(`${this.apiUrl}/${id}`);
  }

  uploadAttachments(issueId: number, formData: FormData) {
    return this.http.post(
      `${this.apiUrl}/${issueId}/attachments`,
      formData
    );
  }
  createIssue(issue: Issue) {
  return this.http.post<Issue>(this.apiUrl, issue);
}
updateIssue(id: number, issue: Issue) {
  return this.http.put<Issue>(`${this.apiUrl}/${id}`, issue);
}

}