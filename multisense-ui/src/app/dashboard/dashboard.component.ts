import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DeviceService, Device } from '../services/device.service';

@Component({
    selector: 'app-dashboard',
    standalone: true,
    imports: [CommonModule],
    templateUrl: './dashboard.component.html',
    styleUrl: './dashboard.component.scss'
})
export class DashboardComponent implements OnInit {
    devices: Device[] = [];
    onlineCount = 0;
    offlineCount = 0;

    constructor(private deviceService: DeviceService) { }

    ngOnInit(): void {
        this.deviceService.getAllDevices().subscribe(data => {
            this.devices = data;
            this.calculateStats();
        });
    }

    calculateStats() {
        this.onlineCount = this.devices.filter(d => d.status === 'ONLINE').length;
        this.offlineCount = this.devices.filter(d => d.status === 'OFFLINE').length;
    }
}
