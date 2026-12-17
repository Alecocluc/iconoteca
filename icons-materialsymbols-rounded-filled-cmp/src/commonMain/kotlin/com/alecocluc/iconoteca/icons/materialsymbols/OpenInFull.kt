package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.OpenInFull: ImageVector
    get() {
        if (_OpenInFull != null) {
            return _OpenInFull!!
        }
        _OpenInFull = ImageVector.Builder(
            name = "OpenInFull",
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
                lineTo(120f, 570f)
                quadTo(120f, 557.25f, 128.68f, 548.62f)
                quadTo(137.35f, 540f, 150.18f, 540f)
                quadTo(163f, 540f, 171.5f, 548.62f)
                quadTo(180f, 557.25f, 180f, 570f)
                lineTo(180f, 738f)
                lineTo(738f, 180f)
                lineTo(570f, 180f)
                quadTo(557.25f, 180f, 548.63f, 171.32f)
                quadTo(540f, 162.65f, 540f, 149.82f)
                quadTo(540f, 137f, 548.63f, 128.5f)
                quadTo(557.25f, 120f, 570f, 120f)
                lineTo(810f, 120f)
                quadTo(822.75f, 120f, 831.38f, 128.62f)
                quadTo(840f, 137.25f, 840f, 150f)
                lineTo(840f, 390f)
                quadTo(840f, 402.75f, 831.32f, 411.37f)
                quadTo(822.65f, 420f, 809.82f, 420f)
                quadTo(797f, 420f, 788.5f, 411.37f)
                quadTo(780f, 402.75f, 780f, 390f)
                lineTo(780f, 222f)
                lineTo(222f, 780f)
                lineTo(390f, 780f)
                quadTo(402.75f, 780f, 411.38f, 788.68f)
                quadTo(420f, 797.35f, 420f, 810.18f)
                quadTo(420f, 823f, 411.38f, 831.5f)
                quadTo(402.75f, 840f, 390f, 840f)
                lineTo(150f, 840f)
                close()
            }
        }.build()
        return _OpenInFull!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInFull: ImageVector? = null
