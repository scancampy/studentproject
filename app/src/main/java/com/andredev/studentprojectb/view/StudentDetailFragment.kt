package com.andredev.studentprojectb.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.andredev.studentprojectb.R
import com.andredev.studentprojectb.databinding.FragmentStudentDetailBinding
import com.andredev.studentprojectb.databinding.FragmentStudentListBinding
import com.andredev.studentprojectb.viewmodel.DetailViewModel
import com.andredev.studentprojectb.viewmodel.ListViewModel

class StudentDetailFragment : Fragment() {
  private lateinit var binding: FragmentStudentDetailBinding
  private lateinit var viewModel: DetailViewModel

  override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
    super.onViewCreated(view, savedInstanceState)

    viewModel = ViewModelProvider(this).get(DetailViewModel::class.java)
    viewModel.fetch()
    displayStudent()
  }

  fun displayStudent() {
    // mulai proses mengamati/observe studentLD dari DetailViewModel
    // lalu tampilkan datanya pada textView
    viewModel.studentLD.observe(viewLifecycleOwner, Observer {
      binding.txtStudentID.setText(it.id)
      binding.txtStudentName.setText(it.name)
      binding.txtStudentBod.setText(it.bod)
      binding.txtStudentPhone.setText(it.phone)
    })

  }

  override fun onCreateView(
    inflater: LayoutInflater, container: ViewGroup?,
    savedInstanceState: Bundle?
  ): View? {
    binding = FragmentStudentDetailBinding.inflate(
      inflater,  container, false
    )
    return binding.root
  }

}