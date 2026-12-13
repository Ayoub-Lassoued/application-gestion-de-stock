export interface Stock {
    idS: number;
    quantiteS: number;
    produit: {
        idP: number;
        nomP: string;
    };
    status?: string;
}
