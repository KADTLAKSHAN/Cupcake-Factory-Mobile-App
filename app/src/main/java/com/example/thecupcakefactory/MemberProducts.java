package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

public class MemberProducts extends AppCompatActivity {

    EditText txtSearch;

    TextView msg;

    Spinner spinner;

    DB_Operations db_operations;

    String catName;

    String categoryName[];

    String useremail;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_products);

        txtSearch = findViewById(R.id.txtCusSearch);
        spinner = findViewById(R.id.spinnerCus);
        msg = findViewById(R.id.lblWelcomeCus);
        db_operations = new DB_Operations(this);

        msg.setText("Welcome " + getIntent().getStringExtra("Useremail").toUpperCase());
        useremail = getIntent().getStringExtra("Useremail");

        try {
            String sql = "SELECT * FROM tblCategory";
            Cursor c = db_operations.getReadableDatabase().rawQuery(sql, null);
            categoryName = new String[c.getCount()];
            c.moveToFirst();

            for (int i = 0; i < categoryName.length; i++) {
                categoryName[i] = c.getString(1);
                c.moveToNext();
            }

            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,categoryName);
            spinner.setAdapter(adapter);

        }catch (Exception ex){
            Log.e("ID","Error " + ex.getMessage());
        }

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                catName = adapterView.getItemAtPosition(i).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        Intent searchpage = new Intent(this,ViewAllProductsSearchBar.class);

        txtSearch.setOnKeyListener(new View.OnKeyListener() {

            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {

                if(keyEvent.getAction() == KeyEvent.ACTION_DOWN && i == KeyEvent.KEYCODE_ENTER){

                    searchpage.putExtra("searchvalue",txtSearch.getText().toString());
                    startActivity(searchpage);
                    return true;
                }
                return false;
            }
        });

    }

    public void viewAll(View view){
        Intent intent = new Intent(this,ViewAllProductsCus.class);
        startActivity(intent);
    }

    public void viewAllCategories(View view){
        Intent intent = new Intent(this,ViewAllProductsCusCategory.class);
        intent.putExtra("CatName",catName);
        startActivity(intent);
    }

    public void getCart(View view){
        Intent intent = new Intent(this,ViewCart.class);
        intent.putExtra("uName",useremail);
        startActivity(intent);
    }

    public void myOrder(View view){
        Intent intent = new Intent(this,MyOrders.class);
        intent.putExtra("uName",useremail);
        startActivity(intent);
    }

    public void logout(View view){
        Intent intent = new Intent(this,LoginPage.class);
        startActivity(intent);
    }

    public void about(View view){
        Intent intent = new Intent(this,AboutUs.class);
        startActivity(intent);
    }




}