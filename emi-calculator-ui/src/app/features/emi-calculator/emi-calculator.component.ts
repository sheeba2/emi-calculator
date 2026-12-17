import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { EmiResponse, EmiService } from 'src/app/core/services/emi.service';

@Component({
  selector: 'app-emi-calculator',
  templateUrl: './emi-calculator.component.html',
  styleUrls: ['./emi-calculator.component.css']
})
export class EmiCalculatorComponent {

  emiForm:FormGroup;
  emiResult:EmiResponse|null=null;
  errorMessage ='';
  isLoading = false;

  constructor(
    private fb:FormBuilder,
    private emiService:EmiService
  ){
    this.emiForm = this.fb.group({
      loanAmount:[500000,[Validators.required,Validators.min(1)]],
      annualInterestRate:[8.5,[Validators.required,Validators.min(0)]],
      tenureMonth:[60,[Validators.required,Validators.min(1)]]
    })
  }

  onCalculate():void{
    if(this.emiForm.invalid){
      this.emiForm.markAllAsTouched();
      return;
    }

    this.isLoading = true;
    this.errorMessage='';
    this.emiResult = null;

    this.emiService.calculateEmi(this.emiForm.value).subscribe({
      next:(response)=>{
        this.emiResult = response;
        this.isLoading = false;
      },
      error:(error)=>{
        this.errorMessage='Unable to calculate EMI.Please try again later';
        this.isLoading=false;
        console.error("EMI calculation error",error);

      }
    });

  }

}
