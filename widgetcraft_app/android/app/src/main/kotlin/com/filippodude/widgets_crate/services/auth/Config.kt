package com.filippodude.widgets_crate.services.auth

import com.filippodude.widgets_crate.DEVELOPMENT_MODE

val ANON_TOKEN_FETCHER_URL = if (DEVELOPMENT_MODE) "https://privatetesting.filippodude.cc/register/anon" else "https://widgetcraftappapi.filippodude.cc/register/anon"