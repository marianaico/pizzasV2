package fesa.mariana.pizzasv2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView pizzas, entradas, pollo, postres, bebidas, especialidades;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pizzas = findViewById(R.id.imgPizzas);
        entradas = findViewById(R.id.imgEntradas);
        pollo = findViewById(R.id.imgPollo);
        postres = findViewById(R.id.imgPostres);
        bebidas = findViewById(R.id.imgBebidas);
        especialidades = findViewById(R.id.imgEspecialidades);

        pizzas.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, PizzasActivity.class);
            startActivity(intent);

        });

    }
}
