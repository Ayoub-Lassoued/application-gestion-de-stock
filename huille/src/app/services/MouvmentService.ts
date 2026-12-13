import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Mouvement } from '../model/mouvment.model';
import { MouvementDTO } from '../model/MouvmentDTO.model';
import { MouvementRequestDTO } from '../model/mouvement-request.model';



@Injectable({ providedIn: 'root' })
export class MouvementService {
    private apiUrl = 'http://localhost:8080/mouvments';

    constructor(private http: HttpClient) { }

    getAll(): Observable<MouvementDTO[]> {
        return this.http.get<MouvementDTO[]>(this.apiUrl);
    }

    getById(id: number): Observable<MouvementDTO> {
        return this.http.get<MouvementDTO>(`${this.apiUrl}/${id}`);
    }

    create(dto: MouvementRequestDTO): Observable<MouvementDTO> {
        return this.http.post<MouvementDTO>(this.apiUrl, dto);
    }

    update(id: number, dto: MouvementRequestDTO): Observable<MouvementDTO> {
        return this.http.put<MouvementDTO>(`${this.apiUrl}/${id}`, dto);
    }

    delete(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }
}
