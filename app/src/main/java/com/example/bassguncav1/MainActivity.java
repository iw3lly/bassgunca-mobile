package com.example.bassguncav1;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.bassguncav1.databinding.ActivityMainBinding;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;
    private NavController navController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);
        
        if (navHostFragment != null) {
            navController = navHostFragment.getNavController();
            
            // Configura os destinos principais que não mostram a seta de voltar
            appBarConfiguration = new AppBarConfiguration.Builder(
                    R.id.FirstFragment, R.id.SecondFragment, R.id.ThirdFragment)
                    .setOpenableLayout(binding.drawerLayout)
                    .build();

            // Liga a BottomNavigationView e a NavigationView lateral ao NavController
            NavigationUI.setupWithNavController(binding.bottomNavigation, navController);
            NavigationUI.setupWithNavController(binding.navView, navController);
            
            // Listener customizado para a Sidebar se necessário
            binding.navView.setNavigationItemSelectedListener(this);
        }

        binding.fab.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, CadastroEventoActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.nav_logout) {
            // Lógica de Sair
            getSharedPreferences("user_prefs", MODE_PRIVATE).edit().clear().apply();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }

        // Deixa o NavigationUI cuidar da navegação para os fragments do menu
        boolean handled = NavigationUI.onNavDestinationSelected(item, navController);
        if (handled) {
            binding.drawerLayout.closeDrawer(GravityCompat.START);
        }
        return handled;
    }

    @Override
    public boolean onSupportNavigateUp() {
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }
}
