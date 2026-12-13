export interface MouvementRequestDTO {
    idP: number;
    idU: number;
    typeM: 'ENTREE' | 'SORTIE';
    quantiteM: number;
}
