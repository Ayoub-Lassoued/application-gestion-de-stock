import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Commande } from "../model/commande.model";
import { CommandeDTO } from "../model/commandeDTO.model";
import { Observable } from "rxjs";
import { Produit } from "../model/produit.model";
import { Fornisseur } from "../model/fornisseur.model";
import { Stock } from "../model/stock.model";

@Injectable({
    providedIn: 'root'
})
export class CommandeService {


    private baseCommande = 'http://localhost:8080/commandes';
    private baseProduit = 'http://localhost:8080/produits';
    private baseFournisseur = 'http://localhost:8080/fournisseurs';
    private baseStock = 'http://localhost:8080/stocks';

    constructor(private http: HttpClient) { }
    getAllCommandes(): Observable<Commande[]> {
        return this.http.get<Commande[]>(this.baseCommande);
    }

    getCommandeById(id: number): Observable<Commande> {
        return this.http.get<Commande>(`${this.baseCommande}/${id}`);
    }

    createCommande(dto: CommandeDTO): Observable<Commande> {
        return this.http.post<Commande>(this.baseCommande, dto);
    }

    updateCommande(id: number, dto: CommandeDTO): Observable<Commande> {
        return this.http.put<Commande>(`${this.baseCommande}/${id}`, dto);
    }

    deleteCommande(id: number): Observable<void> {
        return this.http.delete<void>(`${this.baseCommande}/${id}`);
    }

  
    getProduits(): Observable<Produit[]> {
        return this.http.get<Produit[]>(this.baseProduit);
    }

  
    getFournisseurs(): Observable<Fornisseur[]> {
        return this.http.get<Fornisseur[]>(this.baseFournisseur);
    }
   



    getStockByProduit(idP: number): Observable<Stock> {
        return this.http.get<Stock>(`${this.baseStock}/produit/${idP}`);
    }

}