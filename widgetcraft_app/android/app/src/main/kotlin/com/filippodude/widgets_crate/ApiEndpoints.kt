package com.filippodude.widgets_crate

object ApiEndpoints {
    private val BASE_URL = if (DEVELOPMENT_MODE) "https://privatetesting.filippodude.cc" else  "https://widgetcraftappapi.filippodude.cc"
    val ANON_TOKEN_FETCHER_URL = "$BASE_URL/register/anon"
    val WIDGET_ADD_ANALYTICS_URL = "$BASE_URL/analytics/addwidget"
    object Widgets {
        val MINECRAFT = "$BASE_URL/widgets/minecraft"
    }
}
