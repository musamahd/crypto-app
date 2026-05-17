package hr.algebra.crypto.framework
import android.annotation.SuppressLint
import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.ActivityInfo
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import android.os.Handler
import android.os.Looper
import androidx.preference.PreferenceManager
import android.view.View
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.view.animation.AnimationUtils
import androidx.core.content.edit
import androidx.core.content.getSystemService
import androidx.core.view.WindowCompat
import hr.algebra.crypto.CryptoReceiver

fun View.applyAnimation(animationId: Int)
=startAnimation(AnimationUtils.loadAnimation(context,animationId))

inline fun <reified T: Activity> Context.startActivity(){
    startActivity((Intent(this, T::class.java)).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) })
}

inline fun <reified T: BroadcastReceiver> Context.sendBroadcast(){
    sendBroadcast(
        Intent(this,  T::class.java)
    )
}


@SuppressLint("SourceLockedOrientationActivity")
fun Activity.screenSetup() {
    // Lock orientation
    requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

    // Hide navigation bar (leave status bar)
    WindowCompat.setDecorFitsSystemWindows(window, false)

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        window.insetsController?.apply {
            hide(WindowInsets.Type.navigationBars())
            systemBarsBehavior = WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
    } else {
        @Suppress("DEPRECATION")
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
    }


}
fun callDelayed(delay: Long,work: ()-> Unit){
    Handler(Looper.getMainLooper()).postDelayed(
        work,
        delay
    )
}

fun Context.getBooleanPreference(key:String)=
    PreferenceManager.getDefaultSharedPreferences(this)
        .getBoolean(key,false)

fun Context.setBooleanPreference(key:String,value: Boolean=true)=
    PreferenceManager.getDefaultSharedPreferences(this)
        .edit {
            putBoolean(key , value)
        }
fun Context.isOnline():Boolean{
    val connectivityManager= getSystemService<ConnectivityManager>()
    connectivityManager?.activeNetwork?.let{network ->
        connectivityManager.getNetworkCapabilities(network)?.let{capabilities ->
            return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)
                    || capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
        }
    }
    return false
}

fun formatNumber(value: Double?): String {
    if (value == null) return "N/A"

    return when {
        value >= 1_000_000_000 -> String.format("%.2f B", value / 1_000_000_000)
        value >= 1_000_000 -> String.format("%.2f M", value / 1_000_000)
        value >= 1_000 -> String.format("%.2f K", value / 1_000)
        else -> value.toString()
    }
}

