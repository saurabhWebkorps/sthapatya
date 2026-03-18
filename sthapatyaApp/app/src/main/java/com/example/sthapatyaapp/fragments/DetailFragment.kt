package com.example.sthapatyaapp.fragments

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.sthapatyaapp.R
import com.example.sthapatyaapp.models.Data

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [DetailFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class DetailFragment() : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private var addressDetail: Data? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)

        }
    addressDetail=BlankFragment.addressdata
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return ComposeView(requireContext()).apply {
            setContent {
                addressDetail?.let { AddresslistDetail(it) }
            }
        }
    }
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun AddresslistDetail(address: Data){
        Card (

            Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(12.dp))

        {

            Column (Modifier.padding(8.dp)){
                Text(text = "****ADDRESS DETAILS*****", fontWeight = FontWeight.Bold, modifier = Modifier.padding(14.dp))
                Image(
                    painter = painterResource(id = R.drawable.img), // Reference your image here
                    contentDescription = stringResource(id = R.string.app_name), // Provide content description for accessibility
                    contentScale = ContentScale.Crop, // Scale the image to fill the bounds of the Box
                    modifier = Modifier.size(100.dp) // Make the image fill the Box
                )
                Text(text = address.city, fontWeight = FontWeight.Bold)
                Text(text = address.buildingNumber, fontWeight = FontWeight.Bold)
                Text(text = address.country, fontWeight = FontWeight.Bold)
                Text(text = address.longitude.toString(), fontWeight = FontWeight.Bold)
                Text(text = address.latitude.toString(), fontWeight = FontWeight.Bold)
                Text(text = address.zipcode, fontWeight = FontWeight.Bold)
                Text(text = address.streetName, fontWeight = FontWeight.Bold)
            }
        }
    }
    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment DetailFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            DetailFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}