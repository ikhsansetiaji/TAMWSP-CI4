package com.example.mahasiswaapp.utils

import android.app.Activity
import com.google.android.material.snackbar.Snackbar

object SnackbarHelper {

    fun showError(activity: Activity, message: String) {
        Snackbar.make(
            activity.findViewById(android.R.id.content),
            message,
            Snackbar.LENGTH_LONG
        ).show()
    }

    fun showSuccess(activity: Activity, message: String) {
        Snackbar.make(
            activity.findViewById(android.R.id.content),
            message,
            Snackbar.LENGTH_SHORT
        ).show()
    }

    fun showWithAction(
        activity: Activity,
        message: String,
        actionText: String,
        action: () -> Unit
    ) {
        Snackbar.make(
            activity.findViewById(android.R.id.content),
            message,
            Snackbar.LENGTH_INDEFINITE
        ).setAction(actionText) {
            action()
        }.show()
    }
}
