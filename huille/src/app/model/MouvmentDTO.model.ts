export interface MouvementDTO {
    idM: number;
    idP: number;
    produitNom: string;
    idU: number;
    userNom: string;
    typeM: 'ENTREE' | 'SORTIE';
    quantiteM: number;
    dateM: string; 
}
