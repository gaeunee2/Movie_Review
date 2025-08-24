package dduw.com.mobile.finalreport

import android.app.Activity
import android.view.LayoutInflater
import android.widget.TextView
import android.widget.Toast

fun Activity.showCustomToast(message: String) {
    val inflater = LayoutInflater.from(this)
    val layout = inflater.inflate(R.layout.custom_toast, null)

    val text = layout.findViewById<TextView>(R.id.toast_text)
    text.text = message

    val toast = Toast(this.applicationContext)
    toast.duration = Toast.LENGTH_SHORT
    toast.view = layout
    toast.show()
}