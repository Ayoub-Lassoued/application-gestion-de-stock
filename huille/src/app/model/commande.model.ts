export interface Commande {
    idC: number;
    quantiteC: number;
    dateCommande: string;
    dateReception: string;
    status?: string;
    produit?: { idP: number, nomP: string };
    fournisseur?: { idF: number, nomF: string };
}