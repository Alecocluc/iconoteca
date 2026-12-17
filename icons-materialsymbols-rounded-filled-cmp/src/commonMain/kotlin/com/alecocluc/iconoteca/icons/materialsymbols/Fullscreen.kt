package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Fullscreen: ImageVector
    get() {
        if (_Fullscreen != null) {
            return _Fullscreen!!
        }
        _Fullscreen = ImageVector.Builder(
            name = "Fullscreen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 780f)
                lineTo(283f, 780f)
                quadTo(295.75f, 780f, 304.38f, 788.68f)
                quadTo(313f, 797.35f, 313f, 810.18f)
                quadTo(313f, 823f, 304.38f, 831.5f)
                quadTo(295.75f, 840f, 283f, 840f)
                lineTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.37f)
                quadTo(120f, 822.75f, 120f, 810f)
                lineTo(120f, 677f)
                quadTo(120f, 664.25f, 128.68f, 655.62f)
                quadTo(137.35f, 647f, 150.18f, 647f)
                quadTo(163f, 647f, 171.5f, 655.62f)
                quadTo(180f, 664.25f, 180f, 677f)
                lineTo(180f, 780f)
                close()
                moveTo(780f, 780f)
                lineTo(780f, 677f)
                quadTo(780f, 664.25f, 788.68f, 655.62f)
                quadTo(797.35f, 647f, 810.18f, 647f)
                quadTo(823f, 647f, 831.5f, 655.62f)
                quadTo(840f, 664.25f, 840f, 677f)
                lineTo(840f, 810f)
                quadTo(840f, 822.75f, 831.38f, 831.37f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(677f, 840f)
                quadTo(664.25f, 840f, 655.63f, 831.32f)
                quadTo(647f, 822.65f, 647f, 809.82f)
                quadTo(647f, 797f, 655.63f, 788.5f)
                quadTo(664.25f, 780f, 677f, 780f)
                lineTo(780f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 283f)
                quadTo(180f, 295.75f, 171.32f, 304.37f)
                quadTo(162.65f, 313f, 149.82f, 313f)
                quadTo(137f, 313f, 128.5f, 304.37f)
                quadTo(120f, 295.75f, 120f, 283f)
                lineTo(120f, 150f)
                quadTo(120f, 137.25f, 128.63f, 128.62f)
                quadTo(137.25f, 120f, 150f, 120f)
                lineTo(283f, 120f)
                quadTo(295.75f, 120f, 304.38f, 128.68f)
                quadTo(313f, 137.35f, 313f, 150.18f)
                quadTo(313f, 163f, 304.38f, 171.5f)
                quadTo(295.75f, 180f, 283f, 180f)
                lineTo(180f, 180f)
                close()
                moveTo(780f, 180f)
                lineTo(677f, 180f)
                quadTo(664.25f, 180f, 655.63f, 171.32f)
                quadTo(647f, 162.65f, 647f, 149.82f)
                quadTo(647f, 137f, 655.63f, 128.5f)
                quadTo(664.25f, 120f, 677f, 120f)
                lineTo(810f, 120f)
                quadTo(822.75f, 120f, 831.38f, 128.62f)
                quadTo(840f, 137.25f, 840f, 150f)
                lineTo(840f, 283f)
                quadTo(840f, 295.75f, 831.32f, 304.37f)
                quadTo(822.65f, 313f, 809.82f, 313f)
                quadTo(797f, 313f, 788.5f, 304.37f)
                quadTo(780f, 295.75f, 780f, 283f)
                lineTo(780f, 180f)
                close()
            }
        }.build()
        return _Fullscreen!!
    }

@Suppress("ObjectPropertyName")
private var _Fullscreen: ImageVector? = null
