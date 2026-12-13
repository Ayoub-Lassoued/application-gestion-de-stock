import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Produit } from '../model/produit.model';

@Injectable({
    providedIn: 'root'
})
export class ProduitService {
    private baseUrl = 'http://localhost:8080/produits';

    constructor(private http: HttpClient) { }

    getProduits(): Observable<Produit[]> {
        return this.http.get<Produit[]>(this.baseUrl);
    }

    getProduitById(id: number): Observable<Produit> {
        return this.http.get<Produit>(`${this.baseUrl}/${id}`);
    }

    createProduit(produit: Produit): Observable<Produit> {
        // 🚫 PAS DE fournisseur ici
        return this.http.post<Produit>(this.baseUrl, produit);
    }

    updateProduit(id: number, produit: Produit): Observable<Produit> {
     
        return this.http.put<Produit>(`${this.baseUrl}/${id}`, produit);
    }

    deleteProduit(id: number): Observable<void> {
        return this.http.delete<void>(`${this.baseUrl}/${id}`);
    }

    uploadImage(file: File): Observable<{ filename: string }> {
        const formData = new FormData();
        formData.append('file', file);
        return this.http.post<{ filename: string }>(`${this.baseUrl}/upload`, formData);
    }
}
