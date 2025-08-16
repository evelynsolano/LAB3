package com.example.myapplab;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private final List<Fragment> fragmentList = new ArrayList<>();
    private final List<String> fragmentTitleList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializamos ViewPager2 y TabLayout
        viewPager = findViewById(R.id.viewPager);
        tabLayout = findViewById(R.id.tabLayout);

        // Agregamos fragmentos y títulos
        fragmentList.add(new MascotaFragment());
        fragmentTitleList.add("Mascotas");

        fragmentList.add(new PerfilFragment());
        fragmentTitleList.add("Perfil");

        // Configuramos el adaptador de ViewPager2
        viewPager.setAdapter(new MainFragmentStateAdapter(this));

        // Conectamos TabLayout con ViewPager2
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(fragmentTitleList.get(position))
        ).attach();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_contacto) {
            startActivity(new Intent(this, ContactoActivity.class));
            return true;
        } else if (id == R.id.menu_acerca_de) {
            startActivity(new Intent(this, AcercaDeActivity.class));
            return true;
        } else if (id == R.id.action_favoritos) { // NUEVO: Manejo de Favoritos
            startActivity(new Intent(this, FavoritosActivity.class));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Adaptador para ViewPager2
    private class MainFragmentStateAdapter extends FragmentStateAdapter {
        public MainFragmentStateAdapter(@NonNull AppCompatActivity activity) {
            super(activity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            return fragmentList.get(position);
        }

        @Override
        public int getItemCount() {
            return fragmentList.size();
        }
    }
}

