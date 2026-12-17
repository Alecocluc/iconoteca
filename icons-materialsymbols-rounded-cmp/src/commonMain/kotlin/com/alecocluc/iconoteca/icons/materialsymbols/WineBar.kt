package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.WineBar: ImageVector
    get() {
        if (_WineBar != null) {
            return _WineBar!!
        }
        _WineBar = ImageVector.Builder(
            name = "WineBar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 780f)
                lineTo(450f, 595f)
                quadTo(351f, 581f, 295.5f, 515.3f)
                quadTo(240f, 449.59f, 240f, 360f)
                lineTo(240f, 150f)
                quadTo(240f, 137.25f, 248.63f, 128.62f)
                quadTo(257.25f, 120f, 270f, 120f)
                lineTo(690f, 120f)
                quadTo(702.75f, 120f, 711.38f, 128.62f)
                quadTo(720f, 137.25f, 720f, 150f)
                lineTo(720f, 360f)
                quadTo(720f, 449.59f, 664.5f, 515.3f)
                quadTo(609f, 581f, 510f, 595f)
                lineTo(510f, 780f)
                lineTo(610f, 780f)
                quadTo(622.75f, 780f, 631.38f, 788.68f)
                quadTo(640f, 797.35f, 640f, 810.18f)
                quadTo(640f, 823f, 631.38f, 831.5f)
                quadTo(622.75f, 840f, 610f, 840f)
                lineTo(350f, 840f)
                quadTo(337.25f, 840f, 328.63f, 831.32f)
                quadTo(320f, 822.65f, 320f, 809.82f)
                quadTo(320f, 797f, 328.63f, 788.5f)
                quadTo(337.25f, 780f, 350f, 780f)
                lineTo(450f, 780f)
                close()
                moveTo(600.5f, 492.5f)
                quadTo(652f, 445f, 658f, 390f)
                lineTo(302f, 390f)
                quadTo(307f, 445f, 358.86f, 492.5f)
                quadTo(410.71f, 540f, 479.86f, 540f)
                quadTo(549f, 540f, 600.5f, 492.5f)
                close()
                moveTo(300f, 330f)
                lineTo(660f, 330f)
                lineTo(660f, 180f)
                lineTo(300f, 180f)
                lineTo(300f, 330f)
                close()
                moveTo(480f, 540f)
                close()
            }
        }.build()
        return _WineBar!!
    }

@Suppress("ObjectPropertyName")
private var _WineBar: ImageVector? = null
