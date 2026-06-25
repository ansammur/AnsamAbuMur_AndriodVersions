package com.example.androidversions;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.androidversions.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {
    public static ActivityMainBinding mainBinding ;
    private ArrayList<AndroidVersion> versionList ;
    private AndroidVersionAdapter adapter;
    private boolean isSorted = false ;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initData();

        adapter= new AndroidVersionAdapter(versionList,this );
        mainBinding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        mainBinding.recyclerView.setAdapter(adapter);


        mainBinding.sortBtn.setOnClickListener(v -> {
            if (!isSorted){
                versionList.sort((v1,v2)->v1.getCodeName().compareToIgnoreCase(v2.getCodeName()));
                isSorted = true;
                adapter.notifyDataSetChanged();

            }
        });
    }

    private void initData(){
        versionList = new ArrayList<>();
        versionList.add(new AndroidVersion(R.drawable.ic_dount , "Dount", "Version: 1.6"));
        versionList.add(new AndroidVersion(R.drawable.ic_eclair , "Éclair", "Version: 2.0-2.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_froyo , "Froyo", "Version: 2.2-2.2.3"));
        versionList.add(new AndroidVersion(R.drawable.ic_gingerbread , "Gingerbread", "Version: 2.3-2.3.7"));
        versionList.add(new AndroidVersion(R.drawable.ic_honeycomb_sandwich , "Honeycomb Sandwich", "Version: 3.0-3.2.6"));
        versionList.add(new AndroidVersion(R.drawable.ic_jellybean , "Jelly Bean", "Version: 4.1-4.3.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_kitkat , "KitKat", "Version: 4.4-4.4.4"));
        versionList.add(new AndroidVersion(R.drawable.ic_lollipop , "Lollipop", "Version: 5.0-5.1.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_marshmallow , "Marshmallow", "Version: 6.0-6.0.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_nougat , "Nougat", "Version: 7.0-7.1.2"));
        versionList.add(new AndroidVersion(R.drawable.ic_oreo , "Oreo", "Version: 8.0-8.1"));
    }
}