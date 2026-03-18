package com.example.sthapatyaapp.fragments

import android.os.Bundle
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.sthapatyaapp.R
import com.example.sthapatyaapp.models.Data
import com.example.sthapatyaapp.viewmodel.ViewModel
import kotlinx.coroutines.flow.StateFlow

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [BlankFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class BlankFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private val viewModel: ViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return ComposeView(requireContext()).apply {
            setContent {
                UserScreen(viewModel)
            }
        }
    }
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun UserScreen(viewModel: ViewModel) {

        val users = viewModel.userList
        val searchQuery = rememberSaveable { mutableStateOf("") }

        val filteredUsers = users.filter {
            it.city.contains(searchQuery.value, ignoreCase = true) ||
                    it.country.contains(searchQuery.value, ignoreCase = true)
        }

        Column(modifier = Modifier.fillMaxSize()) {

            // 🔍 SEARCH BAR
            SearchBar(
                query = searchQuery.value,
                onQueryChange = { searchQuery.value = it },
                onSearch = {},
                active = false,
                onActiveChange = {},
                placeholder = { Text("Search by city or country") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Search")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {}

            Text(
                text = "****ADDRESS LIST*****",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(14.dp)
            )

            // 📋 LIST
            LazyColumn {
                items(filteredUsers.size) { index ->
                    AddresslistData(filteredUsers[index])
                }
            }
        }
    }
//


    @OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddresslistData(address: Data){
 Card (
     onClick = { Log.e("userdata", "AddresslistData: clicked" )
         addressdata=address
         openDetails(address)
               },
     Modifier
         .fillMaxWidth()
         .padding(4.dp))

 {
     Column (Modifier.padding(8.dp)){
         Image(
             painter = painterResource(id = R.drawable.img), // Reference your image here
             contentDescription = stringResource(id = R.string.app_name), // Provide content description for accessibility
             contentScale = ContentScale.Crop, // Scale the image to fill the bounds of the Box
             modifier = Modifier.size(50.dp) // Make the image fill the Box
         )
         Text(text = address.city , fontWeight = FontWeight.Bold)
         Text(text = address.buildingNumber , fontWeight = FontWeight.Bold)
         Text(text = address.country, fontWeight = FontWeight.Bold)
         Text(text = address.zipcode, fontWeight = FontWeight.Bold)
         Text(text = address.latitude.toString(), fontWeight = FontWeight.Bold)
         Text(text = address.longitude.toString(), fontWeight = FontWeight.Bold)
     }
 }
}
    fun openDetails(address:Data){
        val nextFragment = DetailFragment()
        val bundle = Bundle()
        // Put data into the bundle

        nextFragment.arguments = bundle

        activity?.supportFragmentManager?.beginTransaction()
            ?.replace(R.id.fragment_container, nextFragment)
            ?.addToBackStack(null) // Optional: allows the user to press the Back button
            ?.commit()
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
       Log.e("userdata", viewModel.userList.toString())
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment BlankFragment.
         */
        // TODO: Rename and change types and number of parameters
        //do it via bundle but in my case there are some errors thats why use companion
lateinit var addressdata:Data
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            BlankFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}