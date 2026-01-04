import { Routes } from '@angular/router';
import { DashboardComponent } from './dashboard/dashboard.component';
import { DeviceManagementComponent } from './device-management/device-management.component';
import { MonitoringComponent } from './monitoring/monitoring.component';
import { UsersComponent } from './users/users.component';

export const routes: Routes = [
    { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
    { path: 'dashboard', component: DashboardComponent },
    { path: 'devices', component: DeviceManagementComponent },
    { path: 'monitoring', component: MonitoringComponent },
    { path: 'users', component: UsersComponent }
];
