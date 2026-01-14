import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-landing',
  standalone: true,
  imports: [RouterLink], // Required for the buttons to work
  templateUrl: './landing.html',
  styleUrl: './landing.css'
})
export class LandingComponent {
  // Logic for the landing page can go here later
}