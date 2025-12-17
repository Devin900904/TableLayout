package id.example.tablelayouttask2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.tablelayouttask2.databinding.FragmentHomeBinding
import com.google.android.material.tabs.TabLayoutMediator


class HomeFragment : Fragment() {
  lateinit var binding: FragmentHomeBinding
  private val animalArray= arrayListOf("Cat","Dog","Elephant")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding=FragmentHomeBinding.inflate(layoutInflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter= ViewPagerAdapter(childFragmentManager,lifecycle)
        binding.viewPager.adapter=adapter
        TabLayoutMediator(binding.tabeLayout,binding.viewPager){
            tab,position->
            tab.text=animalArray[position]
        }.attach()
    }

}