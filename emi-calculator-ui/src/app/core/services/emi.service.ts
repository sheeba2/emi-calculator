import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

export interface EmiRequest {
  loanAmount: number;
  annualInterestRate: number;
  tenureMonths: number;
}

export interface EmiResponse {
  monthlyEmi: number;
  totalPayment: number;
  totalInterest: number;
}

@Injectable({
  providedIn: 'root'
})
export class EmiService {

  private apiUrl = 'http://localhost:8080/api/v1/emi/calculate';

  constructor(private http:HttpClient) { }

  calculateEmi(request:EmiRequest):Observable<EmiResponse>{
    return this.http.post<EmiResponse>(this.apiUrl,request);
  }
}
