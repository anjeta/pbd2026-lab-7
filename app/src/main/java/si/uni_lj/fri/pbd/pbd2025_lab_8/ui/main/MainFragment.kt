package si.uni_lj.fri.pbd.pbd2025_lab_8.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import si.uni_lj.fri.pbd.pbd2025_lab_8.Product
import si.uni_lj.fri.pbd.pbd2025_lab_8.R
import si.uni_lj.fri.pbd.pbd2025_lab_8.databinding.MainFragmentBinding
import java.util.*


class MainFragment : Fragment() {

    private var _binding: MainFragmentBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    private var mViewModel: MainViewModel? = null
    private var adapter: ProductListAdapter? = null
    private var productId: TextView? = null
    private var productName: EditText? = null
    private var productQuantity: EditText? = null
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View {
        _binding = MainFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewModel = ViewModelProvider(this).get(MainViewModel::class.java)
        productId = binding.productID
        productName = binding.productName
        productQuantity = binding.productQuantity
        listenerSetup()
        observerSetup()
        recyclerSetup()
    }

    private fun listenerSetup() {
        val addButton = binding.addButton
        val findButton = binding.findButton
        val deleteButton = binding.deleteButton

        addButton.setOnClickListener {
            val name = productName?.text.toString()
            val quantity = productQuantity?.text.toString()
            if (name != "" && quantity != "") {
                // TODO: create a new Product with name and quantity,
                //  insert it in mViewModel and call clearFields()
                val product = Product()
                product.name = name
                product.quantity = quantity.toInt()
                mViewModel?.insertProduct(product)
                clearFields()
            } else {
                productId?.text = "Incomplete information"
            }
        }
        findButton.setOnClickListener {
            // TODO: call mViewModel.findProduct with the name a user set in productName
            val name = productName?.text.toString()
            if (name != "") {
                mViewModel?.findProduct(name)
                clearFields()
            } else {
                productId?.text = "Incomplete information"
            }

        }
        deleteButton.setOnClickListener {
            // TODO: call mViewModel.deleteProducts with the name a user set in productName and then call clearFields()
            val name = productName?.text.toString()
            if (name != "") {
                mViewModel?.deleteProduct(name)
                clearFields()
            } else {
                productId?.text = "Incomplete information"
            }

        }
    }

    private fun observerSetup() {

        // TODO: set observer for mViewModel.allProducts
        mViewModel?.allProducts?.observe(viewLifecycleOwner) { products ->
            adapter?.setProductList(products)
        }


        // TODO: set observer for mViewModel.searchResults
        mViewModel?.searchResults?.observe(viewLifecycleOwner) { products ->
            if (products.isNotEmpty()) {
                productId?.text = String.format(Locale.US, "%d", products[0].id)
                productName?.setText(products[0].name)
                productQuantity?.setText(String.format(Locale.US, "%d", products[0].quantity))
            } else {
                productId?.text = "No Match"
            }
        }

    }

    private fun recyclerSetup() {
        adapter = ProductListAdapter(R.layout.product_list_item)
        val recyclerView: RecyclerView = binding.productRecycler
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = adapter
    }

    private fun clearFields() {
        productId?.text = ""
        productName?.setText("")
        productQuantity?.setText("")
    }

    companion object {
        fun newInstance(): MainFragment {
            return MainFragment()
        }
    }
}
