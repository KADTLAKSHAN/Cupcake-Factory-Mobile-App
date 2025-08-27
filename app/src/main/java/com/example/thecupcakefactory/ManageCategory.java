package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class ManageCategory extends AppCompatActivity {

    EditText txtcatID, txtcatName;
    DB_Operations db_operations;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_category);

        txtcatID = findViewById(R.id.txtCategoryID);
        txtcatName = findViewById(R.id.txtCategoryName);
        db_operations = new DB_Operations(this);
    }

    public void clear(View view){
        txtcatID.setText(null);
        txtcatName.setText(null);
    }

    public boolean checkEmpty(EditText editText){
        return editText.getText().toString().isEmpty();
    }

    public void insertCategory(View view){
        Category category = new Category();

        if(!checkEmpty(txtcatID) && !checkEmpty(txtcatName)){
            try{

                category.setCatID(Integer.parseInt(txtcatID.getText().toString()));
                category.setCatName(txtcatName.getText().toString());


                if(db_operations.insertCategory(category)>0){
                    Toast.makeText(this, "Category Inserted!", Toast.LENGTH_SHORT).show();
                }else{
                    Toast.makeText(this, "Category Not Inserted!", Toast.LENGTH_SHORT).show();
                }

            }catch (Exception ex){
                Toast.makeText(this, "Category Not Inserted!", Toast.LENGTH_SHORT).show();
            }
        }else{
            Toast.makeText(this, "Empty Fields Please Check Again!", Toast.LENGTH_SHORT).show();
        }

    }

    public void findCategory(View view){
        try {
            Category category = db_operations.findCategory(Integer.parseInt(txtcatID.getText().toString()));
            if(category != null){
                txtcatName.setText(category.getCatName());
            }else{
                Toast.makeText(this, "Record Not Found!", Toast.LENGTH_SHORT).show();
            }

        }catch (Exception ex){
            Log.e("Find","Error" + ex.getMessage());
        }
    }

    public void updateCategory(View view){

        try{

            Category category = new Category();
            category.setCatID(Integer.parseInt(txtcatID.getText().toString()));
            category.setCatName(txtcatName.getText().toString());

            if(db_operations.updateCategory(category)>0){
                Toast.makeText(this, "Record updated!", Toast.LENGTH_SHORT).show();
            }

        }catch (Exception ex){
            Log.e("Find","Error " + ex.getMessage());
        }

    }

    public void deleteCategory(View view){

        try{

            if(db_operations.deleteCategory(Integer.parseInt(txtcatID.getText().toString()))>0){
                Toast.makeText(this, "Category record deleted!", Toast.LENGTH_SHORT).show();
            }

        }catch (Exception ex){
            Log.e("Find","Error " + ex.getMessage());
        }

    }

    public void viewAllCategories(View view){
        Intent intent = new Intent(this, ViewAllCatgories.class);
        startActivity(intent);
    }
}