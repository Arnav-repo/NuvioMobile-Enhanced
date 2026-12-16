package com.lagradost.cloudstream3

import android.app.Activity
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.annotation.StringRes
import java.lang.ref.WeakReference

/** Current-activity ABI used by extensions that need a UI-bound Android context. */
object CommonActivity {
    private var activityReference: WeakReference<Activity>? = null
    private val mainHandler = Handler(Looper.getMainLooper())

    var activity: Activity?
        get() = activityReference?.get()
        private set(value) {
            activityReference = value?.let(::WeakReference)
        }

    fun setActivityInstance(newActivity: Activity?) {
        activity = newActivity
    }

    fun showToast(message: String?, duration: Int? = Toast.LENGTH_SHORT) {
        if (message.isNullOrBlank()) return
        val ctx = activity ?: CloudStreamApp.context ?: return
        mainHandler.post {
            runCatching {
                Toast.makeText(ctx, message, duration ?: Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun showToast(@StringRes id: Int, duration: Int? = Toast.LENGTH_SHORT) {
        val ctx = activity ?: CloudStreamApp.context ?: return
        runCatching { ctx.getString(id) }.getOrNull()?.let { showToast(it, duration) }
    }
}
