import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Stock } from '../model/stock.model';

export interface ProduitStockDTO {
    idP: number;
    nomP: string;
    desP: string;
    prixP: number;
    seuilMin: number;
    quantiteS: number;
    status: string;
    imageP: string;
}

@Injectable({
    providedIn: 'root'
})
export class StockService {
    private baseUrl = 'http://localhost:8080/produits/produits-stock';
    private stockUrl = 'http://localhost:8080/stocks';

    constructor(private http: HttpClient) { }

    getAll(): Observable<ProduitStockDTO[]> {
        return this.http.get<ProduitStockDTO[]>(this.baseUrl);
    }

  
    addQuantite(produitId: number, quantite: number): Observable<Stock> {
        const url = `${this.stockUrl}/produit/${produitId}/add`;
        return this.http.patch<Stock>(url, null, {
            params: { quantite: quantite.toString() }
        });
    }
}