package me.casualcross.kotlin_learn_coffeeshop.Activity

import android.os.Bundle
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import me.casualcross.kotlin_learn_coffeeshop.Adapter.CartAdapter
import me.casualcross.kotlin_learn_coffeeshop.Helper.ChangeNumberItemsListener
import me.casualcross.kotlin_learn_coffeeshop.Helper.ManagmentCart
import me.casualcross.kotlin_learn_coffeeshop.R
import me.casualcross.kotlin_learn_coffeeshop.databinding.ActivityCartBinding

class CartActivity : AppCompatActivity() {
    lateinit var binding: ActivityCartBinding
    lateinit var managementCart: ManagmentCart
    private var tax: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val rootView = findViewById<ViewGroup>(android.R.id.content)
        ViewCompat.setOnApplyWindowInsetsListener(rootView) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        managementCart = ManagmentCart(this)

        calculateCart()
        setVariable()
        initCartList()
    }

    private fun calculateCart()
    {
        val percentTax = 0.02
        val delivery = 15
        tax = ((managementCart.getTotalFee() * percentTax) * 100) / 100.0
        val total = ((managementCart.getTotalFee() + tax + delivery) * 100) / 100
        val itemtotal = (managementCart.getTotalFee() * 100) / 100
        binding.apply{
            totalFeeTxt.text = "$$itemtotal"
            totalTaxTxt.text = "$$tax"
            deliveryTxt.text = "$$delivery"
            totalTxt.text = "$$total"
        }
    }

    private fun setVariable()
    {
        binding.backBtn.setOnClickListener { finish() }
    }

    private fun initCartList()
    {
        binding.apply{
            listView.layoutManager =
                LinearLayoutManager(this@CartActivity, LinearLayoutManager.VERTICAL, false)
            listView.adapter = CartAdapter(
                managementCart.getListCart(),
                this@CartActivity,
                object : ChangeNumberItemsListener{
                    override fun onChanged() {
                        calculateCart()
                    }
                }
            )
        }
    }
}
