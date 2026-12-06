import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { ProductsComponent } from './ui/products/products.component';
import { CustomersComponent } from './ui/customers/customers.component';

const routes: Routes = [
  { path: 'products', component: ProductsComponent, canActivate: [AuthGuard], data: { roles: ['ADMIN'] } },
  { path: 'customers', component: CustomersComponent, canActivate: [AuthGuard], data: { roles: ['USER'] } }
];

@NgModule({ imports: [RouterModule.forRoot(routes)], exports: [RouterModule] })
export class AppRoutingModule {}
