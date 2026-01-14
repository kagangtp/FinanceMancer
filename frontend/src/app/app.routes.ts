import { Routes } from '@angular/router';
import { LandingComponent } from './components/landing/landing'; // Path must match your file tree
import { LoginComponent } from './components/login/login';
import { RegisterComponent } from './components/register/register';

export const routes: Routes = [
  { path: '', component: LandingComponent },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent }
];