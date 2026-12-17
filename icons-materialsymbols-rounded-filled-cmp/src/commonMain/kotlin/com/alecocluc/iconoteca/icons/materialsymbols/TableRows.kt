package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TableRows: ImageVector
    get() {
        if (_TableRows != null) {
            return _TableRows!!
        }
        _TableRows = ImageVector.Builder(
            name = "TableRows",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.37f)
                quadTo(120f, 822.75f, 120f, 810f)
                lineTo(120f, 670f)
                quadTo(120f, 657.25f, 128.63f, 648.62f)
                quadTo(137.25f, 640f, 150f, 640f)
                lineTo(810f, 640f)
                quadTo(822.75f, 640f, 831.38f, 648.62f)
                quadTo(840f, 657.25f, 840f, 670f)
                lineTo(840f, 810f)
                quadTo(840f, 822.75f, 831.38f, 831.37f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(150f, 840f)
                close()
                moveTo(150f, 580f)
                quadTo(137.25f, 580f, 128.63f, 571.37f)
                quadTo(120f, 562.75f, 120f, 550f)
                lineTo(120f, 410f)
                quadTo(120f, 397.25f, 128.63f, 388.62f)
                quadTo(137.25f, 380f, 150f, 380f)
                lineTo(810f, 380f)
                quadTo(822.75f, 380f, 831.38f, 388.62f)
                quadTo(840f, 397.25f, 840f, 410f)
                lineTo(840f, 550f)
                quadTo(840f, 562.75f, 831.38f, 571.37f)
                quadTo(822.75f, 580f, 810f, 580f)
                lineTo(150f, 580f)
                close()
                moveTo(150f, 320f)
                quadTo(137.25f, 320f, 128.63f, 311.37f)
                quadTo(120f, 302.75f, 120f, 290f)
                lineTo(120f, 150f)
                quadTo(120f, 137.25f, 128.63f, 128.62f)
                quadTo(137.25f, 120f, 150f, 120f)
                lineTo(810f, 120f)
                quadTo(822.75f, 120f, 831.38f, 128.62f)
                quadTo(840f, 137.25f, 840f, 150f)
                lineTo(840f, 290f)
                quadTo(840f, 302.75f, 831.38f, 311.37f)
                quadTo(822.75f, 320f, 810f, 320f)
                lineTo(150f, 320f)
                close()
            }
        }.build()
        return _TableRows!!
    }

@Suppress("ObjectPropertyName")
private var _TableRows: ImageVector? = null
