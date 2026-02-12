package com.indra.financeapp.utils
import com.google.gson.Gson
import java.io.File
class SyncHelper {

    object SyncHelper {
        fun exportData(context: Context, transactions: List<Transaction>): String {
            val json = Gson().toJson(transactions)
            val file = File(context.getExternalFilesDir(null), "finance_backup.json")
            file.writeText(json)
            // Share file via Intent (pakai ShareCompat)
            return file.path
        }

        fun importData(jsonString: String): List<Transaction> {
            return Gson().fromJson(jsonString, Array<Transaction>::class.java).toList()
        }
    }
}