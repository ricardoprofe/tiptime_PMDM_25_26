package com.example.tiptime.ui

import androidx.annotation.StringRes
import com.example.tiptime.R

enum class Routes(@StringRes val title: Int) {
    Start(title = R.string.app_name),
    EditTip(title = R.string.edit_tip),
    TipResult(title = R.string.tip_result);

    val route: String
        get() = name

    companion object {
        const val TIP_ID_ARG = "tipId"
    }

    /**
     * The route pattern that accepts a tip id argument, e.g. "EditTip/{tipId}"
     */
    fun withArg(): String = "$route/{$TIP_ID_ARG}"

    /**
     * Build a concrete route for the given id, e.g. "EditTip/3"
     */
    fun createRouteFor(id: Int): String = "$route/$id"
}