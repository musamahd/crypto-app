package hr.algebra.crypto
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import hr.algebra.crypto.api.CryptoWorker
import hr.algebra.crypto.databinding.ActivitySplashScreenBinding
import hr.algebra.crypto.framework.applyAnimation
import hr.algebra.crypto.framework.callDelayed
import hr.algebra.crypto.framework.getBooleanPreference
import hr.algebra.crypto.framework.isOnline
import hr.algebra.crypto.framework.screenSetup
import hr.algebra.crypto.framework.startActivity

private const val DELAY= 3000L
const val DATA_IMPORTED= "hr.algebra.crypto.data_imported"
class SplashScreenActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashScreenBinding

    @SuppressLint("SourceLockedOrientationActivity")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        redirect()
        startAnimations()
        screenSetup()
    }
    private fun startAnimations() {

        binding.ivSplash.applyAnimation(R.anim.rotate)
        binding.tvSplash.applyAnimation(R.anim.loading)
    }
    private fun redirect() {

        if (getBooleanPreference(DATA_IMPORTED)) {
            callDelayed(DELAY){startActivity<HostActivity>()}
        }
        else{
            if (isOnline()){
                WorkManager.getInstance(context=this)
                    .apply {
                        enqueueUniqueWork(
                            DATA_IMPORTED,
                            ExistingWorkPolicy.KEEP,
                            OneTimeWorkRequest.from(
                                CryptoWorker::class.java
                            )
                        )
                    }
            } else
            {
                binding.tvSplash.text= getString(R.string.no_internet)
                callDelayed(DELAY) {finish() }
            }
        }
    }
}




