import { HttpClient } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

@Component({ selector: 'app-order-details', templateUrl: './order-details.component.html' })
export class OrderDetailsComponent implements OnInit {
  orderId!: string;
  orderDetails: any;

  constructor(private http: HttpClient, private route: ActivatedRoute) {
    this.orderId = this.route.snapshot.params['id'];
  }

  ngOnInit() {
    this.http.get('http://localhost:8089/api/orders/' + this.orderId).subscribe({
      next: data => this.orderDetails = data,
      error: err => console.log(err)
    });
  }

  getTotal(order: any): number {
    let total = 0;
    for (const pi of order.productItems) {
      total += pi.price * pi.quantity;
    }
    return total;
  }
}
