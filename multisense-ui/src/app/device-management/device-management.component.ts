import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { DeviceService, Device } from '../services/device.service';

@Component({
    selector: 'app-device-management',
    standalone: true,
    imports: [CommonModule, FormsModule],
    templateUrl: './device-management.component.html',
    styleUrl: './device-management.component.scss'
})
export class DeviceManagementComponent implements OnInit {
    devices: Device[] = [];
    selectedDevice: Device = this.getEmptyDevice();
    isEditing = false;

    constructor(private deviceService: DeviceService) { }

    ngOnInit(): void {
        this.loadDevices();
    }

    loadDevices() {
        this.deviceService.getAllDevices().subscribe(data => {
            this.devices = data;
        });
    }

    getEmptyDevice(): Device {
        return { name: '', type: '', status: 'OFFLINE', ipAddress: '', configuration: '' };
    }

    onSelect(device: Device) {
        this.selectedDevice = { ...device };
        this.isEditing = true;
    }

    onCancel() {
        this.selectedDevice = this.getEmptyDevice();
        this.isEditing = false;
    }

    onSave() {
        if (this.selectedDevice.id) {
            this.deviceService.updateDevice(this.selectedDevice.id, this.selectedDevice).subscribe(() => {
                this.loadDevices();
                this.onCancel();
            });
        } else {
            this.deviceService.createDevice(this.selectedDevice).subscribe(() => {
                this.loadDevices();
                this.onCancel();
            });
        }
    }

    onDelete(id: number | undefined) {
        if (id) {
            this.deviceService.deleteDevice(id).subscribe(() => {
                this.loadDevices();
                if (this.selectedDevice.id === id) {
                    this.onCancel();
                }
            });
        }
    }
}
