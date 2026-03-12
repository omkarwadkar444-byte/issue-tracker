import { Routes } from '@angular/router';
import { IssueList } from './features/issues/issue-list/issue-list';
import { IssueCreate } from './features/issues/issue-create/issue-create';
import { IssueDetails } from './features/issues/issue-details/issue-details';
import { IssueEdit } from './features/issues/issue-edit/issue-edit';

export const routes: Routes = [

  { path: '', redirectTo: 'issues', pathMatch: 'full' },

  { path: 'issues', component: IssueList },

  { path: 'issues/new', component: IssueCreate },

  { path: 'issues/:id', component: IssueDetails },

  { path: 'issues/:id/edit', component: IssueEdit }

];