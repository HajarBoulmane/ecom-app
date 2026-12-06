import { HttpClient } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';

@Component({ selector: 'app-products', templateUrl: './products.component.html' })
export class ProductsComponent implements OnInit {
  products: any;

  constructor(private http: HttpClient) {}

  ngOnInit() {
    this.http.get('http://localhost:8087/api/products').subscribe({
      next: data => this.products = data,
      error: err => console.log(err)
    });
  }
}
