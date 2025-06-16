import {AfterViewInit, Component, ViewChild} from '@angular/core';
import {
  MatCell, MatCellDef,
  MatColumnDef,
  MatHeaderCell, MatHeaderCellDef,
  MatHeaderRow, MatHeaderRowDef, MatRow, MatRowDef,
  MatTable,
  MatTableDataSource
} from '@angular/material/table';
import {ApiService} from '../api.service';
import {MatFormField, MatInput, MatLabel} from '@angular/material/input';
import {MatSort, MatSortModule} from '@angular/material/sort';
import {FormsModule} from '@angular/forms';
import {MatButton} from '@angular/material/button';

@Component({
  selector: 'app-search-table',
  imports: [
    MatLabel,
    MatFormField,
    FormsModule,
    MatTable,
    MatColumnDef,
    MatHeaderCell,
    MatCell,
    MatInput,
    MatButton,
    MatSort,
    MatSortModule,
    MatHeaderRow,
    MatRow,
    MatCellDef,
    MatHeaderCellDef,
    MatHeaderRowDef,
    MatRowDef
  ],
  templateUrl: './search-table.html',
  styleUrl: './search-table.scss'
})
export class SearchTable implements AfterViewInit{
  displayedColumns: string[] = ['id', 'name', 'cuisine', 'ingredients', 'instructions'];
  dataSource = new MatTableDataSource<any>([]);
  dishKeyword = '';
  cuisineKeyword = '';
  @ViewChild(MatSort) sort!: MatSort;

  constructor(private apiService: ApiService) {}

  ngAfterViewInit(): void {
    this.dataSource.sort = this.sort;
  }

  onSearch(): void {
    const query = this.dishKeyword || this.cuisineKeyword;

    this.apiService.search(query).subscribe(data => {
      this.dataSource.data = data;
      this.dataSource.sort = this.sort;
    });
  }
}
