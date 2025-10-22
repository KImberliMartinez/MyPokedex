package martinez.kimberlil.mypokedex

import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.contract.ActivityResultContracts.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import martinez.kimberlil.mypokedex.storage.ImageCloud

class AddPokemonActivity : AppCompatActivity() {
    lateinit var thumbnail: ImageView;
    var uri:Uri?=null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_pokemon)
          val cloudinary =  ImageCloud()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        cloudinary.initCloudinary(this)
        val etPokemonNumber: EditText = findViewById(R.id.pokemon_number)
        val etPokemonName: EditText = findViewById(R.id.pokemon_name)
        val btnSelectImage: Button = findViewById(R.id.imagePicker)
        val btnSave: Button = findViewById(R.id.savePokemon)
        thumbnail = findViewById(R.id.pokemon_image)

        val galleryLauncher = registerForActivityResult(GetContent()) {
                uri: Uri?->
                uri?.let{
                    changeImage(uri)
                    this.uri=uri
                }
            }

        btnSelectImage.setOnClickListener {
            galleryLauncher.launch("image/*")
        }

        btnSave.setOnClickListener {
            if(uri!= null) {
                val url = cloudinary.uploadImage(uri!!)
                Log.i("Foto subida",url)
            }
        }
    }
    fun changeImage(uri: Uri) {
        try {
            thumbnail.setImageURI(uri)
        } catch (e: Exception) {
            Toast.makeText(this, "HUno error al seleccionar la iamgen",Toast.LENGTH_SHORT)
        }
    }
}