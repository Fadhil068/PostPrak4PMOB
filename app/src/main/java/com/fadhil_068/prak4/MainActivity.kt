package com.fadhil_068.prak4

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.fadhil_068.prak4.R
import com.fadhil_068.prak4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var nomorUrut = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinner()

        binding.btnSimpan.setOnClickListener {
            simpanData()
        }

        binding.btnReset.setOnClickListener {
            resetData()
        }
    }

    private fun setupSpinner() {
        ArrayAdapter.createFromResource(
            this,
            R.array.marital_status_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerStatusMenikah.adapter = adapter
        }
    }

    private fun simpanData() {
        val namaLengkap = binding.etNamaLengkap.text.toString().trim()
        val nik = binding.etNIK.text.toString().trim()
        val kabupaten = binding.etKabupaten.text.toString().trim()
        val kecamatan = binding.etKecamatan.text.toString().trim()
        val desa = binding.etDesa.text.toString().trim()
        val rt = binding.etRT.text.toString().trim()
        val rw = binding.etRW.text.toString().trim()

        val selectedJkId = binding.rgJenisKelamin.checkedRadioButtonId
        val jenisKelamin = if (selectedJkId != -1) {
            findViewById<RadioButton>(selectedJkId).text.toString()
        } else {
            ""
        }

        val statusMenikah = binding.spinnerStatusMenikah.selectedItem.toString()

        if (namaLengkap.isEmpty() || nik.isEmpty() || jenisKelamin.isEmpty() || rt.isEmpty() || rw.isEmpty()) {
            Toast.makeText(this, "Nama, NIK, RT, RW dan Jenis Kelamin wajib diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        if (statusMenikah == "Pilih Status") {
            Toast.makeText(this, "Status menikah wajib dipilih!", Toast.LENGTH_SHORT).show()
            return
        }

        val dataWarga = """
            $nomorUrut. $namaLengkap ($jenisKelamin) - $statusMenikah
            NIK: $nik
            Alamat: RT $rt/RW $rw, $desa, $kecamatan, $kabupaten
        """.trimIndent()

        binding.tvDaftarWarga.append(dataWarga + "\n\n")

        nomorUrut++

        clearFormInputs()

        Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
    }

    private fun clearFormInputs() {
        binding.etNamaLengkap.text.clear()
        binding.etNIK.text.clear()
        binding.etKabupaten.text.clear()
        binding.etKecamatan.text.clear()
        binding.etDesa.text.clear()
        binding.etRT.text.clear()
        binding.etRW.text.clear()

        binding.rgJenisKelamin.clearCheck()

        binding.spinnerStatusMenikah.setSelection(0)
    }

    private fun resetData() {
        clearFormInputs()

        binding.tvDaftarWarga.text = ""

        nomorUrut = 1

        Toast.makeText(this, "Data telah di hapus", Toast.LENGTH_SHORT).show()
    }
}