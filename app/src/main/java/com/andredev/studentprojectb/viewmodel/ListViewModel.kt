package com.andredev.studentprojectb.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.andredev.studentprojectb.model.Student
import com.andredev.studentprojectb.util.FileHelper
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.firebase.crashlytics.buildtools.reloc.com.google.common.reflect.TypeToken
import com.google.gson.Gson

class ListViewModel(application: Application):
  AndroidViewModel(application) {
  val studentsLD = MutableLiveData<ArrayList<Student>>()
  val studentLoadErrorLD = MutableLiveData<Boolean>()
  val loadingLD = MutableLiveData<Boolean>()
  val TAG = "volleyTag"
  private var queue: RequestQueue? = null

  fun testSaveFile() {
    val fileHelper = FileHelper(getApplication())
    fileHelper.writeToFile("Hello, world!")
    val content = fileHelper.readFromFile()
    Log.d("print_file", content)
    Log.d("print_file", fileHelper.getFilePath())
  }

  fun refresh() {
    loadingLD.value = true 			// progress bar start muncul
    studentLoadErrorLD.value = false  	// tidak ada error

    queue = Volley.newRequestQueue( getApplication() )
    val url = "https://www.jsonkeeper.com/b/LLMW"
    val stringRequest = StringRequest(
      Request.Method.GET, url, {
        val sType = object : TypeToken<List<Student>>() { }.type
        val result = Gson().fromJson<List<Student>>(it, sType)
        studentsLD.value = result as ArrayList<Student>?
        loadingLD.value = false
        Log.d("showvoley", result.toString())

        val filehelper = FileHelper(getApplication())
        val jsonString = Gson().toJson(result)
        Log.d("print_file_write", jsonString)
        filehelper.writeToFile(jsonString)

        val resultfromfile =
          Gson().fromJson<List<Student>>(filehelper.readFromFile(), sType)
        Log.d("print_file_read", resultfromfile.toString())

      }, {
        Log.d("showvoley", it.toString())
        studentLoadErrorLD.value = true
        loadingLD.value = false
      }
    )
    stringRequest.tag = TAG
    queue?.add(stringRequest)


//    studentsLD.value = arrayListOf(
//      Student("16055","Nonie","1998/03/28","5718444778","http://dummyimage.com/75x100"
//          + ".jpg/cc0000/ffffff"),
//      Student("13312","Rich","1994/12/14","3925444073","http://dummyimage.com/75x100" +
//          ".jpg/5fa2dd/ffffff"),
//      Student("11204","Dinny","1994/10/07","6827808747",
//        "http://dummyimage.com/75x100.jpg/5fa2dd/ffffff1")
//    )

    studentLoadErrorLD.value = false
    loadingLD.value = false
  }

  override fun onCleared() {
    super.onCleared()
    queue?.cancelAll(TAG)
  }


}

