import { provideHttpClient } from '@angular/common/http';
import { bootstrapApplication } from '@angular/platform-browser';
import { AppComponent } from './app/app.component';

/*
 * A modern Angular app can bootstrap a standalone component directly, so an
 * AppModule/NgModule is not needed for this small application.
 */
bootstrapApplication(AppComponent, {
  providers: [
    // Makes HttpClient available through Angular's dependency-injection system.
    provideHttpClient()
  ]
}).catch((error: unknown) => {
  // Failure to bootstrap is fatal, so keep the original browser error visible.
  console.error(error);
});
