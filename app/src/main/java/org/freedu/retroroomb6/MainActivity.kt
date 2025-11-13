package org.freedu.retroroomb6

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import org.freedu.retroroomb6.databinding.ActivityMainBinding
import org.freedu.retroroomb6.room.AppDatabase
import org.freedu.retroroomb6.shared.UserAdapter
import org.freedu.retroroomb6.shared.UserRepository
import org.freedu.retroroomb6.shared.UserViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: UserAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = UserAdapter()
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(this)


        val db = AppDatabase.getDatabase(this)
        val repo = UserRepository(db)
        val viewModel = UserViewModel(repo)


        viewModel.users.observe(this, Observer {
            adapter.setUsers(it)
        })
        viewModel.fetchUsers()

    }
}