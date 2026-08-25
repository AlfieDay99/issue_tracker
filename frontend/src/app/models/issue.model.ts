/*
 * These union types mirror the Java enums. A finite TypeScript type catches
 * spelling mistakes while still matching the JSON strings used over HTTP.
 */
export type IssueStatus = 'TODO' | 'IN_PROGRESS' | 'DONE';
export type IssuePriority = 'LOW' | 'MEDIUM' | 'HIGH';

/** Shape of an issue returned by the Spring API. */
export interface Issue {
  id: number;
  title: string;
  description: string;
  status: IssueStatus;
  priority: IssuePriority;
  // JSON has no date type; Java Instant arrives as an ISO-8601 string.
  createdAt: string;
}

/** Shape of the POST request; server-owned fields are deliberately absent. */
export interface CreateIssueRequest {
  title: string;
  description: string;
  priority: IssuePriority;
}

/** Shape of the PATCH request used to change an issues status. */
export interface UpdateIssueStatusRequest {
  status: IssueStatus;
}

