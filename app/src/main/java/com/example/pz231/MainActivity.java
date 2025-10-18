 package com.example.pz231;

 import android.os.Bundle;
 import android.view.View;
 import android.widget.Button;
 import android.widget.EditText;
 import androidx.appcompat.app.AppCompatActivity;

 public class MainActivity extends AppCompatActivity implements View.OnClickListener {

     private EditText etDisplay;
     private Button btnZero, btnOne, btnTwo, btnThree, btnFour, btnFive, btnSix, btnSeven, btnEight, btnNine;
     private Button btnAdd, btnSubtract, btnMultiply, btnDivide, btnEquals, btnDecimal, btnClear, btnDelete;

     private String currentNumber = "";
     private String operation = "";
     private double firstNumber = 0;
     private boolean isNewOperation = true;

     @Override
     protected void onCreate(Bundle savedInstanceState) {
         super.onCreate(savedInstanceState);
         setContentView(R.layout.activity_main);

         // Initialize views
         initViews();

         // Set click listeners
         setClickListeners();
     }

     private void initViews() {
         etDisplay = findViewById(R.id.etDisplay);

         // Number buttons
         btnZero = findViewById(R.id.btnZero);
         btnOne = findViewById(R.id.btnOne);
         btnTwo = findViewById(R.id.btnTwo);
         btnThree = findViewById(R.id.btnThree);
         btnFour = findViewById(R.id.btnFour);
         btnFive = findViewById(R.id.btnFive);
         btnSix = findViewById(R.id.btnSix);
         btnSeven = findViewById(R.id.btnSeven);
         btnEight = findViewById(R.id.btnEight);
         btnNine = findViewById(R.id.btnNine);

         // Operation buttons
         btnAdd = findViewById(R.id.btnAdd);
         btnSubtract = findViewById(R.id.btnSubtract);
         btnMultiply = findViewById(R.id.btnMultiply);
         btnDivide = findViewById(R.id.btnDivide);
         btnEquals = findViewById(R.id.btnEquals);
         btnDecimal = findViewById(R.id.btnDecimal);
         btnClear = findViewById(R.id.btnClear);
         btnDelete = findViewById(R.id.btnDelete);
     }

     private void setClickListeners() {
         // Number buttons
         btnZero.setOnClickListener(this);
         btnOne.setOnClickListener(this);
         btnTwo.setOnClickListener(this);
         btnThree.setOnClickListener(this);
         btnFour.setOnClickListener(this);
         btnFive.setOnClickListener(this);
         btnSix.setOnClickListener(this);
         btnSeven.setOnClickListener(this);
         btnEight.setOnClickListener(this);
         btnNine.setOnClickListener(this);

         // Operation buttons
         btnAdd.setOnClickListener(this);
         btnSubtract.setOnClickListener(this);
         btnMultiply.setOnClickListener(this);
         btnDivide.setOnClickListener(this);
         btnEquals.setOnClickListener(this);
         btnDecimal.setOnClickListener(this);
         btnClear.setOnClickListener(this);
         btnDelete.setOnClickListener(this);
     }

     @Override
     public void onClick(View v) {
         int id = v.getId();

         if (id == R.id.btnZero || id == R.id.btnOne || id == R.id.btnTwo ||
                 id == R.id.btnThree || id == R.id.btnFour || id == R.id.btnFive ||
                 id == R.id.btnSix || id == R.id.btnSeven || id == R.id.btnEight ||
                 id == R.id.btnNine) {
             // Number buttons
             appendNumber(((Button) v).getText().toString());
         }
         else if (id == R.id.btnAdd || id == R.id.btnSubtract ||
                 id == R.id.btnMultiply || id == R.id.btnDivide) {
             // Operation buttons
             setOperation(((Button) v).getText().toString());
         }
         else if (id == R.id.btnEquals) {
             // Equals button
             calculateResult();
         }
         else if (id == R.id.btnDecimal) {
             // Decimal point
             addDecimalPoint();
         }
         else if (id == R.id.btnClear) {
             // Clear button
             clearAll();
         }
         else if (id == R.id.btnDelete) {
             // Delete button
             deleteLastCharacter();
         }
     }

     private void appendNumber(String number) {
         if (isNewOperation) {
             currentNumber = number;
             isNewOperation = false;
         } else {
             currentNumber += number;
         }
         etDisplay.setText(currentNumber);
     }

     private void setOperation(String op) {
         if (!currentNumber.isEmpty()) {
             firstNumber = Double.parseDouble(currentNumber);
             operation = op;
             isNewOperation = true;
         }
     }

     private void calculateResult() {
         if (!operation.isEmpty() && !currentNumber.isEmpty()) {
             double secondNumber = Double.parseDouble(currentNumber);
             double result = 0;

             switch (operation) {
                 case "+":
                     result = firstNumber + secondNumber;
                     break;
                 case "-":
                     result = firstNumber - secondNumber;
                     break;
                 case "×":
                     result = firstNumber * secondNumber;
                     break;
                 case "/":
                     if (secondNumber != 0) {
                         result = firstNumber / secondNumber;
                     } else {
                         etDisplay.setText("Error");
                         clearAll();
                         return;
                     }
                     break;
             }

             // Format result to remove .0 if it's an integer
             if (result == (long) result) {
                 etDisplay.setText(String.valueOf((long) result));
             } else {
                 etDisplay.setText(String.valueOf(result));
             }

             currentNumber = String.valueOf(result);
             operation = "";
             isNewOperation = true;
         }
     }

     private void addDecimalPoint() {
         if (isNewOperation) {
             currentNumber = "0.";
             isNewOperation = false;
         } else if (!currentNumber.contains(".")) {
             currentNumber += ".";
         }
         etDisplay.setText(currentNumber);
     }

     private void clearAll() {
         currentNumber = "";
         operation = "";
         firstNumber = 0;
         isNewOperation = true;
         etDisplay.setText("0");
     }

     private void deleteLastCharacter() {
         if (!currentNumber.isEmpty()) {
             currentNumber = currentNumber.substring(0, currentNumber.length() - 1);
             if (currentNumber.isEmpty()) {
                 etDisplay.setText("0");
                 isNewOperation = true;
             } else {
                 etDisplay.setText(currentNumber);
             }
         }
     }
 }