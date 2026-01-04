package app.training.dia5_android_2.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import app.training.dia5_android_2.databinding.ItemsTransactionBinding
import app.training.dia5_android_2.model.TransactionModel
import java.text.NumberFormat
import java.util.Locale

class TransactionAdapter(
    private val transactionList: ArrayList<TransactionModel>
) : RecyclerView.Adapter<TransactionAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemsTransactionBinding) : RecyclerView.ViewHolder(binding.root) {
        init {
            binding.root.setOnClickListener {
                val transaction = transactionList[adapterPosition]
                Toast.makeText(binding.root.context, "Details for ID: ${transaction.id}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemsTransactionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val transaction = transactionList[position]

        with(holder.binding) {
            // Set Transaction ID and Date
            tvTransactionId.text = "ID: #${transaction.id}"
            tvDate.text = transaction.date

            // Set Names separately
            tvSenderName.text = transaction.sender
            tvReceiverName.text = transaction.receiver

            val localeID = Locale("in", "ID")
            val formatRupiah = NumberFormat.getCurrencyInstance(localeID)
            tvAmount.text = formatRupiah.format(transaction.amount)

            tvTransactionType.text = transaction.type.take(2).uppercase()

            tvStatus.text = transaction.status.uppercase()
            if (transaction.status.equals("Success", ignoreCase = true)) {
                tvStatus.setTextColor(Color.parseColor("#4CAF50")) // Green
            } else if (transaction.status.equals("Pending", ignoreCase = true)) {
                tvStatus.setTextColor(Color.parseColor("#FF9800")) // Orange
            } else {
                tvStatus.setTextColor(Color.parseColor("#F44336")) // Red
            }
        }
    }

    override fun getItemCount(): Int = transactionList.size
}