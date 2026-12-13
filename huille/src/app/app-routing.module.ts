import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { AuthGuard } from './guards/auth.guard';
import { LoginComponent } from './login/login.component';
import { DashbordComponent } from './dashbord/dashbord.component';
import { UserManagementComponent } from './user-management/user-management.component';
import { FornisseurManagementComponent } from './fornisseur-management/fornisseur-management.component';
import { ProduitManagementComponent } from './produit-management/produit-management.component';
import { MouvmentMangmentComponent } from './mouvment-mangment/mouvment-mangment.component';
import { StockComponent } from './stock/stock.component';
import { CommandeMangmentComponent } from './commande-mangment/commande-mangment.component';
import { LayoutComponent } from './layout/layout.component';

const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },

  { path: 'login', component: LoginComponent },

  {
    path: '',
    component: LayoutComponent,
    canActivate: [AuthGuard], 
    children: [
      
      { path: 'dashbord', component: UserManagementComponent, canActivate: [AuthGuard], data: { role: 'Admin' } },
      { path: 'userMangment', component: UserManagementComponent, canActivate: [AuthGuard], data: { role: 'Admin' } },
      { path: 'fornisseurMangment', component: FornisseurManagementComponent, canActivate: [AuthGuard], data: { role: 'Admin' } },
      { path: 'produitMangment', component: ProduitManagementComponent, canActivate: [AuthGuard], data: { role: 'Admin' } },
      { path: 'stockMangment', component: StockComponent, canActivate: [AuthGuard], data: { role: 'Admin' } },
      { path: 'commandeMangment', component: CommandeMangmentComponent, canActivate: [AuthGuard], data: { role: 'Admin' } },

      
      { path: 'mouvmentMangment', component: MouvmentMangmentComponent, canActivate: [AuthGuard] },
    ]
  },

  { path: '**', redirectTo: 'login' }
];



@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
