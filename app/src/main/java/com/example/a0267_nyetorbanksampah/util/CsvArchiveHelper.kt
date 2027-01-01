package com.example.a0267_nyetorbanksampah.util

import android.content.Context
import com.example.a0267_nyetorbanksampah.data.model.DepositItem
import java.io.File

object CsvArchiveHelper {
    private const val FILE_NAME = "arsip_setoran_nyetor.csv"

    fun exportDepositsToCsv(context: Context, deposits: List<DepositItem>): Result<File> {
        return runCatching {
            val file = File(context.filesDir, FILE_NAME)
            val sb = StringBuilder()
            sb.appendLine("ID,Tanggal,Kategori,Estimasi_Kg,Berat_Aktual_Kg,Poin_Didapat,Status,Catatan")

            deposits.forEach { item ->
                val kategori = (item.category?.nama ?: "Kategori #${item.categoryId ?: "-"}").replace(",", " ")
                val catatan = (item.catatan ?: "-").replace(",", " ").replace("\n", " ")
                val tanggal = item.createdAt?.take(16)?.replace("T", " ") ?: "-"
                val aktual = item.beratAktualKg?.toString() ?: "-"
                val poin = item.totalPoin?.toString() ?: "0"

                sb.appendLine("${item.id},$tanggal,$kategori,${item.estimasiBeratKg},$aktual,$poin,${item.status},$catatan")
            }

            file.writeText(sb.toString(), Charsets.UTF_8)
            file
        }
    }

    fun readCsvArchive(context: Context): Result<List<String>> {
        return runCatching {
            val file = File(context.filesDir, FILE_NAME)
            if (!file.exists()) {
                throw IllegalStateException("Belum ada arsip CSV. Klik tombol Ekspor terlebih dahulu.")
            }
            file.readLines(Charsets.UTF_8).filter { it.isNotBlank() }
        }
    }
}