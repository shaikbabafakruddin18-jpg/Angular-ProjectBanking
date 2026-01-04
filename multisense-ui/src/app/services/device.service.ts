import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Device {
    id?: number;
    name: string;
    type: string;
    status: string;
    ipAddress: string;
    configuration: string;
}

@Injectable({
    providedIn: 'root'
})
export class DeviceService {
    private apiUrl = 'http://localhost:8080/api/devices';

    constructor(private http: HttpClient) { }

    getAllDevices(): Observable<Device[]> {
        return this.http.get<Device[]>(this.apiUrl);
    }

    getDevice(id: number): Observable<Device> {
        return this.http.get<Device>(`${this.apiUrl}/${id}`);
    }

    createDevice(device: Device): Observable<Device> {
        return this.http.post<Device>(this.apiUrl, device);
    }

    updateDevice(id: number, device: Device): Observable<Device> {
        return this.http.put<Device>(`${this.apiUrl}/${id}`, device);
    }

    deleteDevice(id: number): Observable<any> {
        return this.http.delete(`${this.apiUrl}/${id}`);
    }
}
