import { Component, OnInit } from '@angular/core';
import { KeycloakService } from 'keycloak-angular';
import { KeycloakProfile } from 'keycloak-js';

@Component({ selector: 'app-root', templateUrl: './app.component.html' })
export class AppComponent implements OnInit {
  profile?: KeycloakProfile;

  constructor(public keycloakService: KeycloakService) {}

  async ngOnInit() {
    if (await this.keycloakService.isLoggedIn()) {
      this.profile = await this.keycloakService.loadUserProfile();
    }
  }

  async handleLogin() {
    await this.keycloakService.login({ redirectUri: window.location.origin });
  }

  handleLogout() {
    this.keycloakService.logout(window.location.origin);
  }
}
