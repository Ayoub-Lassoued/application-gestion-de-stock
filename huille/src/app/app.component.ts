import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  title = 'huille';
  router: any;
  auth: any;
  logout() {
    this.auth.logout();
    this.router.navigate(['/login']);
  }

}
