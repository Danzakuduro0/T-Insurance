package com.tinsurance.app.data

@JsModule("@js-joda/timezone")
@JsNonModule
external object JsJodaTimeZoneModule

@OptIn(ExperimentalJsExport::class)
@JsExport
val browserTimeZones = JsJodaTimeZoneModule
