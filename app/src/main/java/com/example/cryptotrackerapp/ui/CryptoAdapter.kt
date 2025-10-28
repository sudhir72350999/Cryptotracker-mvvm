package com.example.cryptotrackerapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.cryptotrackerapp.R
import com.example.cryptotrackerapp.data.model.Crypto

class CryptoAdapter(private val cryptolist : List<Crypto>)

    : RecyclerView.Adapter<CryptoAdapter.MyViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
      val view  = LayoutInflater.from(parent.context).inflate(R.layout.item_crypto,parent,false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: MyViewHolder,
        position: Int
    ) {
        val cryptos = cryptolist[position]
        holder.name.text = cryptos.name
        holder.price.text = "${cryptos.current_price}"
        Glide.with(holder.itemView).load(cryptos.image).into(holder.image)
    }

    override fun getItemCount(): Int {
        return cryptolist.size
    }

    inner class MyViewHolder(iteview: View): RecyclerView.ViewHolder(iteview){
        val name = iteview.findViewById<TextView>(R.id.name)
        val price = itemView.findViewById<TextView>(R.id.price)
        val image = itemView.findViewById<TextView>(R.id.image)

    }



}