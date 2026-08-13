import { Component, inject, signal } from '@angular/core';
import { DatePipe, TitleCasePipe } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { catchError, finalize, of } from 'rxjs';

interface InterviewSession {
  id: string;
  role: string;
  difficulty: string;
  status: string;
  scheduledAt: string;
  score: number | null;
}

interface Dashboard {
  completedInterviews: number;
  averageScore: number;
  practiceStreak: number;
  upcomingSessions: InterviewSession[];
}

@Component({
  selector: 'app-root',
  imports: [DatePipe, TitleCasePipe],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  private readonly http = inject(HttpClient);
  protected readonly dashboard = signal<Dashboard | null>(null);
  protected readonly loading = signal(true);
  protected readonly error = signal('');
  protected readonly activeNav = signal('Overview');

  constructor() {
    this.loadDashboard();
  }

  protected loadDashboard(): void {
    this.loading.set(true);
    this.error.set('');
    this.http.get<Dashboard>('/api/v1/dashboard')
      .pipe(
        catchError(() => {
          this.error.set('The API is unavailable. Start the Spring Boot service on port 8080.');
          return of(null);
        }),
        finalize(() => this.loading.set(false))
      )
      .subscribe((dashboard) => this.dashboard.set(dashboard));
  }

  protected scheduleInterview(): void {
    const scheduledAt = new Date(Date.now() + 24 * 60 * 60 * 1000).toISOString();
    this.http.post<InterviewSession>('/api/v1/interview-sessions', {
      role: 'Senior Full Stack Engineer',
      difficulty: 'INTERMEDIATE',
      scheduledAt
    }).subscribe({
      next: () => this.loadDashboard(),
      error: () => this.error.set('Unable to schedule the practice interview. Please try again.')
    });
  }
}
