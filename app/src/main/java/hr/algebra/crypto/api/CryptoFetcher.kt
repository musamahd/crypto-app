package hr.algebra.crypto.api
import android.content.Context
import hr.algebra.crypto.CryptoReceiver
import hr.algebra.crypto.framework.sendBroadcast

class CryptoFetcher(private val context: Context) {


    fun fetchItems(count: Int=10)
    {
        //BG
        Thread.sleep(6000)

        context.sendBroadcast<CryptoReceiver>()

    }
}