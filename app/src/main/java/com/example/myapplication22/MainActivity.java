package com.example.myapplication22;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ItemAdapter adapter;
    private List<ItemModel> itemList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        itemList = new ArrayList<>();
        itemList.add(new ItemModel("آیتم اول", "این توضیحات آیتم اول است"));
        itemList.add(new ItemModel("آیتم دوم", "این توضیحات آیتم دوم است"));
        itemList.add(new ItemModel("آیتم سوم", "این توضیحات آیتم سوم است"));
        itemList.add(new ItemModel("آیتم چهارم", "این توضیحات آیتم چهارم است"));
        itemList.add(new ItemModel("آیتم پنجم", "این توضیحات آیتم پنجم است"));

        adapter = new ItemAdapter(itemList, this);
        recyclerView.setAdapter(adapter);
    }
}