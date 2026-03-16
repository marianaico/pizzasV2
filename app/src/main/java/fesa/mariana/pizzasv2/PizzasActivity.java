package fesa.mariana.pizzasv2;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class PizzasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pizzas);

        ImageView pizza1 = findViewById(R.id.pizza1);
        ImageView pizza2 = findViewById(R.id.pizza2);
        ImageView pizza3 = findViewById(R.id.pizza3);
        ImageView pizza4 = findViewById(R.id.pizza4);

        String peperoni = "https://images.pexels.com/photos/4109077/pexels-photo-4109077.jpeg";
        String hawaiana = "https://images.pexels.com/photos/27582703/pexels-photo-27582703.jpeg";
        String mexicana = "https://images.pexels.com/photos/27870595/pexels-photo-27870595.jpeg";
        String queso = "https://images.pexels.com/photos/365459/pexels-photo-365459.jpeg";

        Glide.with(this).load(peperoni).into(pizza1);
        Glide.with(this).load(hawaiana).into(pizza2);
        Glide.with(this).load(mexicana).into(pizza3);
        Glide.with(this).load(queso).into(pizza4);

        pizza1.setOnClickListener(v ->
                Toast.makeText(this,"Pizza Peperoni",Toast.LENGTH_SHORT).show());

        pizza2.setOnClickListener(v ->
                Toast.makeText(this,"Pizza Hawaiana",Toast.LENGTH_SHORT).show());

        pizza3.setOnClickListener(v ->
                Toast.makeText(this,"Pizza Mexicana",Toast.LENGTH_SHORT).show());

        pizza4.setOnClickListener(v ->
                Toast.makeText(this,"Pizza Queso",Toast.LENGTH_SHORT).show());
    }
}