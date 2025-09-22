package com.dotpesa.app.fragments
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.Spinner
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.dotpesa.app.R
import com.dotpesa.app.data.AppDatabase
import com.dotpesa.app.data.Repository
import com.dotpesa.app.ui.CallsAdapter
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class CallsFragment : Fragment() {
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: CallsAdapter
    private lateinit var repo: Repository

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val v = inflater.inflate(R.layout.fragment_calls, container, false)
        recycler = v.findViewById(R.id.recyclerCalls)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        adapter = CallsAdapter()
        recycler.adapter = adapter
        val spinner = v.findViewById<Spinner>(R.id.statusFilterSpinner)
        val db = AppDatabase.getInstance(requireContext()) // helper missing in this skeleton; use DotPesaApp.database in real project
        repo = Repository(db)
        spinner.onItemSelectedListener = object: AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val filter = parent.getItemAtPosition(position).toString()
                lifecycleScope.launch {
                    if (filter == "All") repo.getCallsFlow().collectLatest { adapter.submitList(it) }
                    else repo.getCallsFlow().collectLatest { adapter.submitList(it.filter { it.status == filter.uppercase() }) }
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
        lifecycleScope.launch { repo.getCallsFlow().collectLatest { adapter.submitList(it) } }
        return v
    }
}
