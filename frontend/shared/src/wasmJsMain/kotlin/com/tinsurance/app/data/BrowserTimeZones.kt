package com.tinsurance.app.data

@OptIn(kotlin.js.ExperimentalWasmJsInterop::class)
@JsModule("@js-joda/timezone")
external object JsJodaTimeZoneModule

private val browserTimeZones = JsJodaTimeZoneModule
