package com.example.apicall

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.lifecycleScope
import com.example.apicall.databinding.ActivityMainBinding
import com.example.apicall.model.ApiModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var dataModel: ApiModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnGetData.setOnClickListener {
            getApiData()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun getApiData() {
        dataModel = ApiModel()
        val api = ApiHelper.getInstance().create(ApiInterface::class.java)
        lifecycleScope.launch {
            try {
                val getResult = api.getApiData()
                if (getResult.isSuccessful) {
                    getResult.body()?.let {
                        dataModel.addAll(it)
                        binding.txt.text = dataModel[1].current_price.toString()+"\n"+dataModel[1].total_volume.toString()
                    }
                } else {
                    Log.e("ANKIT", getResult.errorBody().toString())
                }
            } catch (e: Exception) {
                // Handle exceptions, e.g., network issues or parsing errors
                Log.e("ANKIT", "Error: ${e.message}", e)
            }
        }
    }

}