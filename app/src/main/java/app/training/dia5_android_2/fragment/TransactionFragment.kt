package app.training.dia5_android_2.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import app.training.dia5_android_2.adapter.TransactionAdapter
import app.training.dia5_android_2.databinding.FragmentTransactionBinding
import app.training.dia5_android_2.model.TransactionModel

class TransactionFragment : Fragment() {

    private var _binding: FragmentTransactionBinding? = null
    private val binding get() = _binding!!

    private val transactionList = ArrayList<TransactionModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTransactionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize dummy data if empty
        if (transactionList.isEmpty()) {
            initDummyData()
        }

        // Setup RecyclerView
        binding.rvTransaction.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTransaction.adapter = TransactionAdapter(transactionList)
    }

    private fun initDummyData() {
        transactionList.addAll(listOf(
            TransactionModel("TRX001", 150000.0, "Alice W.", "Bob S.", "Success", "30 Dec 2025", "Transfer"),
            TransactionModel("TRX002", 50000.0, "System", "Alice W.", "Success", "30 Dec 2025", "Top Up"),
            TransactionModel("TRX003", 27500.0, "Alice W.", "System", "Pending", "29 Dec 2025", "Payment"),
            TransactionModel("TRX004", 100000.0, "Charlie B.", "Alice W.", "Success", "28 Dec 2025", "Transfer"),
            TransactionModel("TRX005", 75000.0, "Alice W.", "David L.", "Failed", "27 Dec 2025", "Transfer")
        ))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        @JvmStatic
        fun newInstance() = TransactionFragment()
    }
}