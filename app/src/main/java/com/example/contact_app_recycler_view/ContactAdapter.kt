package com.example.contact_app_recycler_view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactAdapter(
    private val fullList: MutableList<Contact>,
    private val listener: OnContactActionListener
) : RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    private val filteredList = mutableListOf<Contact>().also { it.addAll(fullList) }
    private var currentQuery = ""

    interface OnContactActionListener {
        fun onItemClick(contact: Contact)
        fun onEditClick(contact: Contact)
        fun onDeleteClick(contact: Contact)
    }

    class ContactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivProfileImage: ImageView = itemView.findViewById(R.id.ivProfileImage)
        val tvContactName: TextView = itemView.findViewById(R.id.tvContactName)
        val tvContactPhone: TextView = itemView.findViewById(R.id.tvContactPhone)
        val btnEdit: Button = itemView.findViewById(R.id.btnEdit)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_item_contact, parent, false)
        return ContactViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = filteredList[position]

        holder.tvContactName.text = contact.name
        holder.tvContactPhone.text = contact.phone

        if (contact.imageUri != null) {
            holder.ivProfileImage.setImageURI(contact.imageUri)
        } else {
            holder.ivProfileImage.setImageResource(R.drawable.ic_default_contact)
        }

        holder.itemView.setOnClickListener {
            listener.onItemClick(contact)
        }

        holder.btnEdit.setOnClickListener {
            listener.onEditClick(contact)
        }

        holder.btnDelete.setOnClickListener {
            listener.onDeleteClick(contact)
        }
    }

    override fun getItemCount(): Int = filteredList.size

    fun filter(query: String) {
        currentQuery = query
        filteredList.clear()
        if (query.isEmpty()) {
            filteredList.addAll(fullList)
        } else {
            val lower = query.lowercase()
            filteredList.addAll(fullList.filter {
                it.name.lowercase().contains(lower) || it.phone.contains(query)
            })
        }
        notifyDataSetChanged()
    }

    fun refreshFilter() {
        filter(currentQuery)
    }
}
