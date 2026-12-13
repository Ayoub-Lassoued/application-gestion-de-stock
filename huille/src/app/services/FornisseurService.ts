import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Fornisseur } from "../model/fornisseur.model";
import { Observable } from "rxjs";


@Injectable({ providedIn: 'root' })
export class FournisseurService {

    private apiUrl = 'http://localhost:8080/fournisseurs';

    constructor(private http: HttpClient) { }

    getAll() {
        return this.http.get<Fornisseur[]>(this.apiUrl);
    }

    add(f: Fornisseur) {
        return this.http.post<Fornisseur>(this.apiUrl, f);
    }

    delete(id: number) {
        return this.http.delete(`${this.apiUrl}/${id}`);
    }
    update(id: number, f: Fornisseur): Observable<Fornisseur> {
        return this.http.put<Fornisseur>(`${this.apiUrl}/${id}`, f);
    }
    getById(id: number): Observable<Fornisseur> {
        return this.http.get<Fornisseur>(`${this.apiUrl}/${id}`);
    }
}
