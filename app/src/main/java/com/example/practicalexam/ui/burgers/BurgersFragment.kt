package com.example.practicalexam.ui.burgers

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.practicalexam.R
import com.google.android.material.tabs.TabLayout

data class Burger(val name: String, val price: String, val imageResId: Int)

class BurgersFragment : Fragment() {

    private lateinit var tabLayout: TabLayout
    private lateinit var recyclerView: RecyclerView
    private lateinit var emptyView: TextView

    private val availableBurgers = listOf(
        Burger("Classic burger", "$7.90", R.drawable.burger_placeholder),
        Burger("Tomato Pasta", "$6.45", R.drawable.pasta_placeholder),
        Burger("Chicken burger", "$4.93", R.drawable.chicken_burger_placeholder)
    )

    private val outOfStockBurgers = emptyList<Burger>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_burgers, container, false)

        tabLayout = view.findViewById(R.id.tab_layout)
        recyclerView = view.findViewById(R.id.burgers_recycler_view)
        emptyView = view.findViewById(R.id.empty_view)

        recyclerView.layoutManager = LinearLayoutManager(context)

        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                when (tab?.position) {
                    0 -> {
                        recyclerView.adapter = BurgerAdapter(availableBurgers)
                        emptyView.visibility = View.GONE
                        recyclerView.visibility = View.VISIBLE
                    }
                    1 -> {
                        if (outOfStockBurgers.isEmpty()) {
                            emptyView.visibility = View.VISIBLE
                            recyclerView.visibility = View.GONE
                        } else {
                            recyclerView.adapter = BurgerAdapter(outOfStockBurgers)
                            emptyView.visibility = View.GONE
                            recyclerView.visibility = View.VISIBLE
                        }
                    }
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {}

            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })

        // Set initial tab
        recyclerView.adapter = BurgerAdapter(availableBurgers)

        return view
    }
}

class BurgerAdapter(private val burgers: List<Burger>) : RecyclerView.Adapter<BurgerAdapter.BurgerViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BurgerViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_burger, parent, false)
        return BurgerViewHolder(view)
    }

    override fun onBindViewHolder(holder: BurgerViewHolder, position: Int) {
        val burger = burgers[position]
        holder.burgerName.text = burger.name
        holder.burgerPrice.text = burger.price
        holder.burgerImage.setImageResource(burger.imageResId)
    }

    override fun getItemCount() = burgers.size

    class BurgerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val burgerName: TextView = itemView.findViewById(R.id.burger_name)
        val burgerPrice: TextView = itemView.findViewById(R.id.burger_price)
        val burgerImage: ImageView = itemView.findViewById(R.id.burger_image)
    }
}