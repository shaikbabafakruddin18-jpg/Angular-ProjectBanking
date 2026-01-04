import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface DataReading {
    id: number;
    deviceId: number;
    readingType: string;
    value: number;
    unit: string;
    timestamp: string;
}

@Injectable({
    providedIn: 'root'
})
export class MonitoringService {
    private apiUrl = 'http://localhost:8080/api/readings';

    constructor(private http: HttpClient) { }

    getReadings(deviceId: number): Observable<DataReading[]> {
        return this.http.get<DataReading[]>(`${this.apiUrl}/device/${deviceId}`);
    }
}
