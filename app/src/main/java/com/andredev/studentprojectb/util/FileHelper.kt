package com.andredev.studentprojectb.util

import android.content.Context
import java.io.File
import java.io.IOException
import java.io.FileOutputStream

class FileHelper(val context: Context) {
  val folderName = "myfolder"
  val fileName = "mydata.txt"

  // function untuk bikin file baru/load file jika sudah ada
  private fun getFile(): File {
    val dir = File(context.filesDir, folderName)
    if (!dir.exists()) {
      dir.mkdirs() // bikin folder jika folder belum ada
    }
    return File(dir, fileName)
  }

  // tulis string ke dalam file
  fun writeToFile(data: String) {
    try {
      val file = getFile()
      FileOutputStream(file, false).use { output ->
        output.write(data.toByteArray())
      }
    } catch (e: IOException) {
      e.printStackTrace()
    }
  }

  // Baca string dari file
  fun readFromFile(): String {
    return try {
      val file = getFile()
      file.bufferedReader().useLines { lines ->
        lines.joinToString("\n")
      }
    } catch (e: IOException) {
      e.printStackTrace().toString()
    }
  }

  // Hapus file
  fun deleteFile(): Boolean {
    return getFile().delete()
  }

  // Menghasilkan string path menuju file
  fun getFilePath(): String {
    return getFile().absolutePath
  }

}