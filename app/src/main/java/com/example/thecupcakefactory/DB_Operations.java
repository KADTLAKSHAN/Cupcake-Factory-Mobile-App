package com.example.thecupcakefactory;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.ArrayAdapter;

import java.util.ArrayList;

public class DB_Operations extends SQLiteOpenHelper {

    public DB_Operations(Context context){super(context,"db_the_cupcake_factory",null,1);}

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String sql = "CREATE TABLE tblUser(uEmail varchar(50) PRIMARY KEY, uFname varchar(80), uLname varchar(80), uPass varchar(80), uType varchar(15))";
        sqLiteDatabase.execSQL(sql);

        sql = "CREATE TABLE tblProduct(pID varchar(25) PRIMARY KEY, pName varchar(80), pPrice DOUBLE, pCatname varchar(80),image BLOG )";
        sqLiteDatabase.execSQL(sql);

        sql = "CREATE TABLE tblCategory(catID INTEGER PRIMARY KEY, catName varchar(80))";
        sqLiteDatabase.execSQL(sql);

        sql = "CREATE TABLE tblCart(cartID INTEGER PRIMARY KEY AUTOINCREMENT, pID varchar(25), pName varchar(80), pPrice DOUBLE)";
        sqLiteDatabase.execSQL(sql);

        sql = "CREATE TABLE tblOrder(oID INTEGER PRIMARY KEY AUTOINCREMENT, uEmail varchar(50), total DOUBLE, status varchar(10))";
        sqLiteDatabase.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        String sql = "DROP TABLE IF EXISTS tblUser";
        sqLiteDatabase.execSQL(sql);

        sql = "DROP TABLE IF EXISTS tblProduct";
        sqLiteDatabase.execSQL(sql);

        sql = "DROP TABLE IF EXISTS tblCategory";
        sqLiteDatabase.execSQL(sql);

        sql = "DROP TABLE IF EXISTS tblCart";
        sqLiteDatabase.execSQL(sql);

        sql="DROP TABLE IF EXISTS tblOrder";
        sqLiteDatabase.execSQL(sql);
    }

    public long insertUser(User user){
        SQLiteDatabase database = getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put("uEmail",user.getuEmail());
        contentValues.put("uFname",user.getuFirstName());
        contentValues.put("uLname",user.getuLastName());
        contentValues.put("uPass",user.getuPassword());
        contentValues.put("uType",user.getuType());

        return database.insert("tblUser",null,contentValues);
    }


    public boolean userLogin(String email, String pass, String ut){
        String sql = "SELECT * FROM tblUser WHERE uEmail='"+email+"' AND uPass='"+pass+"' AND uType='"+ut+"'";
        SQLiteDatabase database = getReadableDatabase();

        Cursor cursor = database.rawQuery(sql,null);
        if(cursor.getCount()==0){
            return false;
        }else{
            return true;
        }
    }

    public ArrayList<User> viewAllUsers(){
        String sql = "SELECT * FROM tblUser";
        SQLiteDatabase db = getReadableDatabase();
        ArrayList<User> userArrayList = new ArrayList<>();

        Cursor cursor = db.rawQuery(sql,null);
        if(cursor.getCount()>0){
            while(cursor.moveToNext()){
                User user = new User();
                user.setuEmail(cursor.getString(0));
                user.setuFirstName(cursor.getString(1));
                user.setuLastName(cursor.getString(2));
                user.setuPassword(cursor.getString(3));
                user.setuType(cursor.getString(4));
                userArrayList.add(user);
            }
        }else{
            userArrayList = null;
        }
        return userArrayList;
    }

    public User findUser(String email){
        String sql = "SELECT * FROM tblUser WHERE uEmail='"+email+"'";
        User user = new User();
        SQLiteDatabase database = getReadableDatabase();

        Cursor cursor = database.rawQuery(sql,null);
        int count = cursor.getCount();
        if(count !=0){
            cursor.moveToFirst();
            user.setuFirstName(cursor.getString(1));
            user.setuLastName(cursor.getString(2));
            user.setuPassword(cursor.getString(3));
            user.setuType(cursor.getString(4));
        }else{
            user = null;
        }
        return user;
    }

    public int updateUser(User u){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("uFname",u.getuFirstName());
        contentValues.put("uLname",u.getuLastName());
        contentValues.put("uPass",u.getuPassword());
        contentValues.put("uType",u.getuType());

        return db.update("tblUser",contentValues,"uEmail='"+u.getuEmail()+"'",null);
    }

    public int deleteUser(String email){
        SQLiteDatabase db = getWritableDatabase();
        return db.delete("tblUser","uEmail='"+email+"'",null);

    }


    public long insertCategory(Category category){
        SQLiteDatabase database = getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put("catID",category.getCatID());
        contentValues.put("catName",category.getCatName());


        return database.insert("tblCategory",null,contentValues);
    }


    public ArrayList<Category> viewAllCategory(){
        String sql = "SELECT * FROM tblCategory";
        SQLiteDatabase db = getReadableDatabase();
        ArrayList<Category> userArrayList = new ArrayList<>();

        Cursor cursor = db.rawQuery(sql,null);
        if(cursor.getCount()>0){
            while(cursor.moveToNext()){
                Category category = new Category();
                category.setCatID(cursor.getInt(0));
                category.setCatName(cursor.getString(1));

                userArrayList.add(category);
            }
        }else{
            userArrayList = null;
        }
        return userArrayList;
    }


    public Category findCategory(int catID){
        String sql = "SELECT * FROM tblCategory WHERE catID='"+catID+"'";
        Category category = new Category();
        SQLiteDatabase database = getReadableDatabase();

        Cursor cursor = database.rawQuery(sql,null);
        int count = cursor.getCount();
        if(count !=0){
            cursor.moveToFirst();
            category.setCatName(cursor.getString(1));

        }else{
            category = null;
        }
        return category;
    }


    public int updateCategory(Category category){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("catName",category.getCatName());


        return db.update("tblCategory",contentValues,"catID='"+category.getCatID()+"'",null);
    }


    public int deleteCategory(int catID){
        SQLiteDatabase db = getWritableDatabase();
        return db.delete("tblCategory","catID='"+catID+"'",null);

    }



    public void insertProduct(Product product){
        ContentValues contentValues = new ContentValues();
        SQLiteDatabase database = getWritableDatabase();

        contentValues.put("pID",product.getpID());
        contentValues.put("pName",product.getpName());
        contentValues.put("pPrice",product.getPrices());
        contentValues.put("pCatname",product.getpCatname());
        contentValues.put("image",product.getImage());

        database.insert("tblProduct",null,contentValues);
    }

    public ArrayList<Product> viewAllProducts(){
        SQLiteDatabase database = getReadableDatabase();
        String sql = "SELECT * FROM tblProduct";

        ArrayList<Product> productArrayList = new ArrayList<>();
        Cursor cursor = database.rawQuery(sql,null);

        if(cursor.getCount()>0){

            while(cursor.moveToNext()){
                Product product = new Product();
                product.setpID(cursor.getString(0));
                product.setpName(cursor.getString(1));
                product.setPrices(cursor.getDouble(2));
                product.setpCatname(cursor.getString(3));
                product.setImage(cursor.getBlob(4));
                productArrayList.add(product);
            }

        }else{
            productArrayList = null;
        }

        return productArrayList;
    }

    public int deleteProduct(String pID){
        SQLiteDatabase db = getWritableDatabase();
        return db.delete("tblProduct","pID='"+pID+"'",null);

    }

    public int updateProduct(Product product){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("pName",product.getpName());
        contentValues.put("pPrice",product.getPrices());
        contentValues.put("pCatname",product.getpCatname());
        contentValues.put("image",product.getImage());


        return db.update("tblProduct",contentValues,"pID='"+product.getpID()+"'",null);
    }

    public Product findProduct(String pID){
        String sql = "SELECT * FROM tblProduct WHERE pID='"+pID+"'";
        Product product = new Product();
        SQLiteDatabase database = getReadableDatabase();

        Cursor cursor = database.rawQuery(sql,null);
        int count = cursor.getCount();
        if(count !=0){
            cursor.moveToFirst();
            product.setpName(cursor.getString(1));
            product.setPrices(cursor.getDouble(2));
            product.setpCatname(cursor.getString(3));
            product.setImage(cursor.getBlob(4));
        }else{
            product = null;
        }
        return product;
    }




    public ArrayList<Product> viewAllCatProducts(String cat){
        SQLiteDatabase database = getReadableDatabase();
        String sql = "SELECT * FROM tblProduct WHERE pCatname='"+cat+"'";

        ArrayList<Product> productArrayList = new ArrayList<>();
        Cursor cursor = database.rawQuery(sql,null);

        if(cursor.getCount()>0){
            while(cursor.moveToNext()){
                Product product = new Product();
                product.setpID(cursor.getString(0));
                product.setpName(cursor.getString(1));
                product.setPrices(cursor.getDouble(2));
                product.setpCatname(cursor.getString(3));
                product.setImage(cursor.getBlob(4));
                productArrayList.add(product);
            }
        }else{
            productArrayList = null;
        }

        return productArrayList;
    }


    public void insertCart(Cart cart){
        SQLiteDatabase database = getWritableDatabase();
        String sql = "INSERT INTO tblCart(pID,pName,pPrice) VALUES('"+cart.getpID()+"','"+cart.getpName()+"',"+cart.getpPrice()+")";
        database.execSQL(sql);
    }

    public int deleteCart(int cartID){
        SQLiteDatabase db = getWritableDatabase();
        return db.delete("tblCart","cartID='"+cartID+"'",null);
    }

    public ArrayList<Cart> viewAllCat(){
        SQLiteDatabase database = getReadableDatabase();
        String sql = "SELECT * FROM tblCart";

        ArrayList<Cart> cartArrayList = new ArrayList<>();
        Cursor cursor = database.rawQuery(sql,null);

        if(cursor.getCount()>0){
            while(cursor.moveToNext()){
                Cart cart = new Cart();
                cart.setCartID(cursor.getInt(0));
                cart.setpID(cursor.getString(1));
                cart.setpName(cursor.getString(2));
                cart.setpPrice(cursor.getDouble(3));
                cartArrayList.add(cart);
            }
        }else{
            cartArrayList = null;
        }

        return cartArrayList;
    }

    public void cartClearAll(){
        SQLiteDatabase db = getWritableDatabase();
        String sql = "DELETE FROM tblCart";
        db.execSQL(sql);
    }

    public void makeOrder(Order order){
        SQLiteDatabase database = getWritableDatabase();
        String sql = "INSERT INTO tblOrder(uEmail,total,status) VALUES('"+order.getuEmail()+"',"+order.getoPrice()+",'pending')";
        database.execSQL(sql);
    }

    public int updateOrderStatus(Order order){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("status",order.getStatus());


        return db.update("tblOrder",contentValues,"oID='"+order.getoID()+"'",null);
    }


    public ArrayList<Order> viewAllMyOrders(String email){
        SQLiteDatabase database = getReadableDatabase();
        String sql = "SELECT * FROM tblOrder WHERE uEmail='"+email+"'";

        ArrayList<Order> orderArrayList = new ArrayList<>();
        Cursor cursor = database.rawQuery(sql,null);

        if(cursor.getCount()>0){

            while(cursor.moveToNext()){
                Order order = new Order();
                order.setoID(cursor.getInt(0));
                order.setuEmail(cursor.getString(1));
                order.setoPrice(cursor.getDouble(2));
                order.setStatus(cursor.getString(3));
                orderArrayList.add(order);
            }

        }else{
            orderArrayList = null;
        }

        return orderArrayList;
    }

    public ArrayList<Order> viewAllOrder(){
        String sql = "SELECT * FROM tblOrder";
        SQLiteDatabase db = getReadableDatabase();
        ArrayList<Order> orderArrayList = new ArrayList<>();

        Cursor cursor = db.rawQuery(sql,null);
        if(cursor.getCount()>0){
            while(cursor.moveToNext()){
                Order order = new Order();
                order.setoID(cursor.getInt(0));
                order.setuEmail(cursor.getString(1));
                order.setoPrice(cursor.getDouble(2));
                order.setStatus(cursor.getString(3));

                orderArrayList.add(order);
            }
        }else{
            orderArrayList = null;
        }
        return orderArrayList;
    }


    public Order findOrder(int oID){
        String sql = "SELECT * FROM tblOrder WHERE oID='"+oID+"'";
        Order order = new Order();
        SQLiteDatabase database = getReadableDatabase();

        Cursor cursor = database.rawQuery(sql,null);
        int count = cursor.getCount();
        if(count !=0){
            cursor.moveToFirst();
            order.setuEmail(cursor.getString(1));
            order.setoPrice(cursor.getDouble(2));
            order.setStatus(cursor.getString(3));

        }else{
            order = null;
        }
        return order;
    }


    public int updateOrder(Order order){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("uEmail",order.getuEmail());
        contentValues.put("total",order.getoPrice());
        contentValues.put("status",order.getStatus());


        return db.update("tblOrder",contentValues,"oID="+order.getoID()+"",null);
    }


    public int deleteOrderRecord(int oID){
        SQLiteDatabase db = getWritableDatabase();
        return db.delete("tblOrder","oID='"+oID+"'",null);

    }


    public ArrayList<Product> searchbarProducts(String pName){
        SQLiteDatabase database = getReadableDatabase();
        String sql = "SELECT * FROM tblProduct WHERE pName LIKE '%"+pName+"%'";

        ArrayList<Product> productArrayList = new ArrayList<>();
        Cursor cursor = database.rawQuery(sql,null);

        if(cursor.getCount()>0){

            while(cursor.moveToNext()){
                Product product = new Product();
                product.setpID(cursor.getString(0));
                product.setpName(cursor.getString(1));
                product.setPrices(cursor.getDouble(2));
                product.setpCatname(cursor.getString(3));
                product.setImage(cursor.getBlob(4));
                productArrayList.add(product);
            }

        }else{
            productArrayList = null;
        }

        return productArrayList;
    }





}


