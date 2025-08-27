package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class ViewAllOrders extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_all_orders);

        DB_Operations db = new DB_Operations(this);

        ArrayList<Order> orderArrayList = db.viewAllOrder();
        ArrayList<String> orderList = new ArrayList<>();

        if(orderArrayList != null){
            int count = orderArrayList.size();
            String orders="";

            for(int i=0; i<count; i++){
                Order c = orderArrayList.get(i);
                orders = "Order ID = "+ c.getoID() + "\n" + "User Email = "+c.getuEmail() + "\n" +"Total Amount = "+c.getoPrice() +"\n"+"Status = "+c.getStatus();
                orderList.add(orders);
            }

            ListView listView;
            listView = findViewById(R.id.lstViewAllSearchbarpro);

            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,orderList);
            listView.setAdapter(adapter);
        }
    }

}