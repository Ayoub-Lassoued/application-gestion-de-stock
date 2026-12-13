export interface CommandeDTO {
    quantiteC: number;
    dateCommande: string;
    dateReception: string;
    status?: string;
    idP: number;
    idF: number;
}