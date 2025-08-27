package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class ManageOrders extends AppCompatActivity {

    EditText txtOrderID,txtOrderEmail,txtOrderPrice;

    Spinner spinner;

    DB_Operations db_operations;

    String status;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_orders);

        txtOrderID = findViewById(R.id.txtManOrderID);
        txtOrderEmail = findViewById(R.id.txtManOrderEmail);
        txtOrderPrice = findViewById(R.id.txtManOrderPrice);
        spinner = findViewById(R.id.spinnerManOrderStatus);
        db_operations = new DB_Operations(this);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,R.array.orderStatus, android.R.layout.simple_spinner_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                status = adapterView.getItemAtPosition(i).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

    }

    public void viewAllOrders(View view){
        Intent intent = new Intent(this,ViewAllOrders.class);
        startActivity(intent);
    }

    public void findOrder(View view){
        try {
            Order order = db_operations.findOrder(Integer.parseInt(txtOrderID.getText().toString()));
            if(order != null){
                txtOrderEmail.setText(order.getuEmail());
                txtOrderPrice.setText(""+order.getoPrice());

                ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,R.array.orderStatus, android.R.layout.simple_spinner_item);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner.setAdapter(adapter);
                String sta = order.getStatus().toString();

                if(sta != null){
                    int sprinnerPosition = adapter.getPosition(sta);
                    spinner.setSelection(sprinnerPosition);
                }
            }else{
                Toast.makeText(this, "Record Not Found!", Toast.LENGTH_SHORT).show();
            }

        }catch (Exception ex){
            Log.e("Find","Error" + ex.getMessage());
        }
    }

    public void updateOrder(View view){

        try{

            Order order = new Order();
            order.setoID(Integer.parseInt(txtOrderID.getText().toString()));
            order.setuEmail(txtOrderEmail.getText().toString());
            order.setoPrice(Double.parseDouble(txtOrderPrice.getText().toString()));
            order.setStatus(status);


            if(db_operations.updateOrderStatus(order)>0){
                Toast.makeText(this, "Order record updated!", Toast.LENGTH_SHORT).show();
            }

        }catch (Exception ex){
            Log.e("Find","Error " + ex.getMessage());
        }

    }

    public void deleteOrder(View view){

        try{

            if(db_operations.deleteOrderRecord(Integer.parseInt(txtOrderID.getText().toString()))>0){
                Toast.makeText(this, "Order record deleted!", Toast.LENGTH_SHORT).show();
            }

        }catch (Exception ex){
            Log.e("Find","Error " + ex.getMessage());
        }

    }

    public void clear(View view){
        txtOrderID.setText(null);
        txtOrderEmail.setText(null);
        txtOrderPrice.setText(null);
        spinner.setAdapter(null);
    }
}