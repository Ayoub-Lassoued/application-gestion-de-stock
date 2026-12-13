export interface Mouvement {
    idM: number;
    typeM: string;
    quantiteM: number;
    dateM: string;
    produit: { idP: number; nomP: string };
    user: { id: number; nom: string };
}