package com.aavidsoft.customview2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.aavidsoft.customview2.databinding.ProductLayoutBinding

class ProductsAdapter(
    private val products : ArrayList<Product>
) : Adapter<ProductsAdapter.ProductViewHolder>(){

    inner class ProductViewHolder(
        private val view : View
    ) : ViewHolder(view) {
        val productBinding : ProductLayoutBinding = ProductLayoutBinding.bind(view)

        /*val imgProduct : ImageView = view.findViewById(R.id.imgProduct)
        val txtProductTitle : TextView = view.findViewById(R.id.txtProductTitle)
        val txtProductPrice : TextView = view.findViewById(R.id.txtProductPrice)*/
    }

    override fun getItemCount() = products.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.product_layout, null)

        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {

        holder.productBinding.product = products[position]

        /*val product = products[position]
        holder.productBinding.imgProduct.setImageResource(product.imageId)
        holder.productBinding.txtProductTitle.text = product.title
        holder.productBinding.txtProductPrice.text = "${product.price}"*/
    }
}