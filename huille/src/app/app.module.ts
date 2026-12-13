import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { LoginComponent } from './login/login.component';
import { DashbordComponent } from './dashbord/dashbord.component';
import { UserManagementComponent } from './user-management/user-management.component';
import { FornisseurManagementComponent } from './fornisseur-management/fornisseur-management.component';
import { ProduitManagementComponent } from './produit-management/produit-management.component';
import { MouvmentMangmentComponent } from './mouvment-mangment/mouvment-mangment.component';
import { StockComponent } from './stock/stock.component';
import { CommandeMangmentComponent } from './commande-mangment/commande-mangment.component';
import { LayoutComponent } from './layout/layout.component';


@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    DashbordComponent,
    UserManagementComponent,
    FornisseurManagementComponent,
    ProduitManagementComponent,
    MouvmentMangmentComponent,
    StockComponent,
    CommandeMangmentComponent,
    LayoutComponent
  ],
  imports: [
    BrowserModule,
    FormsModule,
    HttpClientModule,
    AppRoutingModule,
    ReactiveFormsModule,
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
