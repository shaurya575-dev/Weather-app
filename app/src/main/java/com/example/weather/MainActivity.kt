package com.example.weather
import java.text.SimpleDateFormat
import java.util.*
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.weather.databinding.ActivityMainBinding
//import com.google.android.material.search.SearchView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
//import androidx.appcompat.widget.SearchView
import android.widget.SearchView
import com.google.android.material.color.utilities.ViewingConditions
import java.util.concurrent.locks.Condition

//import com.google.android.material.search.SearchView
//196c2a21efba5ba1f32084496cabc1e6
class MainActivity : AppCompatActivity() {
    fun dayName(timestamp: Long): String {
        val sdf = SimpleDateFormat("EEEE", Locale.getDefault())
        return sdf.format(Date())
    }
    fun time(timestamp: Long): String {
        val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
        return sdf.format(Date(timestamp*1000))
    }

    fun date(): String {
        val sdf = SimpleDateFormat("dd MMMM yyyy", Locale.getDefault())
        return sdf.format(Date())
    }
    private val binding: ActivityMainBinding by lazy()
    {
        ActivityMainBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        fetchweatherdata("jaipur")
        Searchcity()
        }
    private fun Searchcity()
    {
        val searchview=binding.searchView
        searchview.setOnQueryTextListener(object : SearchView.OnQueryTextListener{
            override fun onQueryTextSubmit(p0: String?): Boolean {
                if(p0 != null) {
                    fetchweatherdata(cityname = p0!!)
                }
                return true
            }

            override fun onQueryTextChange(p0: String?): Boolean {
                return true
            }

        })


    }
    private fun fetchweatherdata(cityname: String)
    {
        val retrofit = Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl("https://api.openweathermap.org/data/2.5/")
            .build().create(APIinterface::class.java)
        val response = retrofit.getWeatherData(cityname, "196c2a21efba5ba1f32084496cabc1e6", "metric")
        response.enqueue(object : Callback<weatherapp> {
            override fun onResponse(
                call: Call<weatherapp?>,
                response: Response<weatherapp?>
            ) {
              val responseBody = response.body()
                if(response.isSuccessful && responseBody!=null)
                {
                    val temperature = responseBody.main.temp.toString()
                    val humidity=responseBody.main.temp
                    val wind=responseBody.wind.speed
                    val sunrise=responseBody.sys.sunrise.toLong()
                    val sunset=responseBody.sys.sunset.toLong()
                    val sealevel=responseBody.main.pressure
                    val condition=responseBody.weather.firstOrNull()?.main?:"unknown"
                    val maxtemp=responseBody.main.temp_max
                    val mintemp=responseBody.main.temp_min


                    binding.temp.text="$temperature °C"
binding.weather.text=condition
                    binding.max.text="Max temp =$maxtemp °C"
                    binding.min.text="Min temp =$mintemp °C"
                    binding.humidity.text="$humidity %"
                    binding.windspeed.text="$wind m/s"
                    binding.sunrise.text="${time(sunrise)}"
                    binding.sunset.text="${time(sunset)}"
                    binding.sea.text="$sealevel hpa"
                    binding.condition.text=condition
                    binding.day.text=dayName(System.currentTimeMillis())
                        binding.date.text=date()
                        binding.cityname.text="$cityname"
                     changeimageaccordingtocondition(condition)




                   // Log.d("WeatherApp", "Temperature: $temperature")
                }
            }

            private fun  changeimageaccordingtocondition(conditions: String) {

                when (conditions) {

                    "Clear Sky", "Sunny", "Clear" -> {
                        binding.root.setBackgroundResource(R.drawable.sunny_background)
                        binding.lottieAnimationView.setAnimation(R.raw.sun)
                    }

                    "Partly Clouds", "Clouds", "Overcast", "Mist", "Foggy" -> {
                        binding.root.setBackgroundResource(R.drawable.colud_background)
                        binding.lottieAnimationView.setAnimation(R.raw.cloud)
                    }

                    "Light Rain", "Drizzle", "Moderate Rain", "Showers", "Heavy Rain" -> {
                        binding.root.setBackgroundResource(R.drawable.rain_background)
                        binding.lottieAnimationView.setAnimation(R.raw.rain)
                    }

                    "Light Snow", "Moderate Snow", "Heavy Snow", "Blizzard" -> {
                        binding.root.setBackgroundResource(R.drawable.snow_background)
                        binding.lottieAnimationView.setAnimation(R.raw.snow)
                    }
                    else ->{
                        binding.root.setBackgroundResource(R.drawable.sunny_background)
                        binding.lottieAnimationView.setAnimation(R.raw.sun)
                    }
                }
            }

            override fun onFailure(
                p0: Call<weatherapp?>,
                p1: Throwable
            ) {
                TODO("Not yet implemented")
            }
        })

    }

    }
