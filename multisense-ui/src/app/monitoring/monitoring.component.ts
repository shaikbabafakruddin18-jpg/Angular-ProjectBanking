import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { DeviceService, Device } from '../services/device.service';
import { MonitoringService, DataReading } from '../services/monitoring.service';
import { interval, Subscription, switchMap } from 'rxjs';

@Component({
    selector: 'app-monitoring',
    standalone: true,
    imports: [CommonModule, FormsModule],
    templateUrl: './monitoring.component.html',
    styleUrl: './monitoring.component.scss'
})
export class MonitoringComponent implements OnInit, OnDestroy {
    devices: Device[] = [];
    selectedDeviceId: number | null = null;
    readings: DataReading[] = [];
    autoRefreshSub: Subscription | null = null;

    constructor(
        private deviceService: DeviceService,
        private monitoringService: MonitoringService
    ) { }

    ngOnInit(): void {
        this.deviceService.getAllDevices().subscribe(data => {
            this.devices = data;
        });
    }

    ngOnDestroy(): void {
        this.stopAutoRefresh();
    }

    onDeviceSelect() {
        this.stopAutoRefresh();
        if (this.selectedDeviceId) {
            this.fetchReadings();
            // Auto refresh every 2 seconds
            this.autoRefreshSub = interval(2000).subscribe(() => {
                this.fetchReadings();
            });
        } else {
            this.readings = [];
        }
    }

    fetchReadings() {
        if (this.selectedDeviceId) {
            this.monitoringService.getReadings(this.selectedDeviceId).subscribe(data => {
                // Sort by timestamp descending
                this.readings = data.sort((a, b) => new Date(b.timestamp).getTime() - new Date(a.timestamp).getTime());
            });
        }
    }

    stopAutoRefresh() {
        if (this.autoRefreshSub) {
            this.autoRefreshSub.unsubscribe();
            this.autoRefreshSub = null;
        }
    }
}
