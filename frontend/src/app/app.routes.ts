import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import {SearchTable} from './search-table/search-table';

export const routes: Routes = [
  { path: '', component: SearchTable},
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
