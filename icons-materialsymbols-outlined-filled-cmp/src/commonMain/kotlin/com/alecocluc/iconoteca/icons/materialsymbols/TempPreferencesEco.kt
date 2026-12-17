package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TempPreferencesEco: ImageVector
    get() {
        if (_TempPreferencesEco != null) {
            return _TempPreferencesEco!!
        }
        _TempPreferencesEco = ImageVector.Builder(
            name = "TempPreferencesEco",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 870f)
                quadTo(598f, 870f, 560.37f, 856.4f)
                quadTo(522.74f, 842.8f, 492f, 819f)
                lineTo(461f, 850f)
                quadTo(452.93f, 859f, 440.47f, 859f)
                quadTo(428f, 859f, 420f, 850f)
                quadTo(411f, 841.93f, 411f, 829.47f)
                quadTo(411f, 817f, 420f, 809f)
                lineTo(451f, 778f)
                quadTo(427.2f, 747.12f, 413.6f, 709.32f)
                quadTo(400f, 671.53f, 400f, 630f)
                quadTo(400f, 530f, 470f, 459.5f)
                quadTo(540f, 389f, 640f, 390f)
                lineTo(879f, 390f)
                lineTo(879f, 630f)
                quadTo(881f, 730f, 810.5f, 800f)
                quadTo(740f, 870f, 640f, 870f)
                close()
                moveTo(521.05f, 749f)
                quadTo(529.11f, 757f, 541.55f, 757f)
                quadTo(554f, 757f, 562f, 749f)
                lineTo(661f, 650f)
                quadTo(669f, 641.93f, 669f, 629.47f)
                quadTo(669f, 617f, 660.95f, 609f)
                quadTo(652.89f, 601f, 640.45f, 601f)
                quadTo(628f, 601f, 620f, 609f)
                lineTo(521f, 708f)
                quadTo(513f, 716.07f, 513f, 728.53f)
                quadTo(513f, 741f, 521.05f, 749f)
                close()
                moveTo(200f, 470f)
                quadTo(150.29f, 470f, 115.14f, 434.86f)
                quadTo(80f, 399.71f, 80f, 350f)
                lineTo(80f, 230f)
                lineTo(200f, 230f)
                quadTo(249.71f, 230f, 284.86f, 265.14f)
                quadTo(320f, 300.29f, 320f, 350f)
                lineTo(320f, 470f)
                lineTo(200f, 470f)
                close()
                moveTo(480f, 230f)
                lineTo(480f, 150.42f)
                quadTo(480f, 117f, 503.5f, 93.5f)
                quadTo(527f, 70f, 560.42f, 70f)
                lineTo(640f, 70f)
                lineTo(640f, 149.58f)
                quadTo(640f, 183f, 616.5f, 206.5f)
                quadTo(593f, 230f, 559.58f, 230f)
                lineTo(480f, 230f)
                close()
            }
        }.build()
        return _TempPreferencesEco!!
    }

@Suppress("ObjectPropertyName")
private var _TempPreferencesEco: ImageVector? = null
