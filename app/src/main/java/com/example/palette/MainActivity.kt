package com.example.palette

import android.content.Intent
import android.graphics.BitmapFactory
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.widget.Toolbar
import androidx.core.app.ActivityOptionsCompat
import androidx.palette.graphics.Palette

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.appbar)
        setSupportActionBar(toolbar)

        //importa la imagen desde res/drawable
        val bitmap = BitmapFactory.decodeResource(resources, R.drawable.image1)

        Palette.from(bitmap).generate { palette ->
            palette?.let {
                //variables de colores donde se asigna el color y se asigna al toolbar
                val colorVibrante = it.getVibrantColor(getColor(R.color.purple_500))
                val colorVibranteDark = it.getDarkVibrantColor(getColor(R.color.purple_700))
                val colorMutante = it.getMutedColor(getColor(R.color.purple_200))

                toolbar.setBackgroundColor(colorVibrante)
            }
        }

        val items = ArrayList<Tarjeta>()
        items.add(Tarjeta(R.drawable.image1))
        items.add(Tarjeta(R.drawable.image2))
        items.add(Tarjeta(R.drawable.image3))
        items.add(Tarjeta(R.drawable.image4))
        items.add(Tarjeta(R.drawable.image5))
        items.add(Tarjeta(R.drawable.image6))
        items.add(Tarjeta(R.drawable.image7))
        items.add(Tarjeta(R.drawable.image8))

        val recView = findViewById<RecyclerView>(R.id.recview)
        recView.layoutManager = LinearLayoutManager(this)
        recView.adapter = CardsAdapter(items) { imageView, item ->

            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("imageRes", item.imageRes)

            val options = ActivityOptionsCompat.makeSceneTransitionAnimation(
                this,
                imageView,
                "imageTransition"
            )

            startActivity(intent, options.toBundle())
        }
    }
}