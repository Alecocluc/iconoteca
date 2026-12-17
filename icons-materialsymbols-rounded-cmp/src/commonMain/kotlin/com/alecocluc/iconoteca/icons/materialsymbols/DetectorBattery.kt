package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DetectorBattery: ImageVector
    get() {
        if (_DetectorBattery != null) {
            return _DetectorBattery!!
        }
        _DetectorBattery = ImageVector.Builder(
            name = "DetectorBattery",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 780f)
                lineTo(720f, 780f)
                lineTo(720f, 620f)
                lineTo(320f, 620f)
                lineTo(320f, 780f)
                close()
                moveTo(210f, 840f)
                quadTo(198f, 840f, 189f, 831f)
                quadTo(180f, 822f, 180f, 810f)
                lineTo(180f, 590f)
                quadTo(180f, 577.25f, 189f, 568.62f)
                quadTo(198f, 560f, 210f, 560f)
                lineTo(750f, 560f)
                quadTo(762.75f, 560f, 771.38f, 568.62f)
                quadTo(780f, 577.25f, 780f, 590f)
                lineTo(780f, 650f)
                lineTo(810.18f, 650f)
                quadTo(823f, 650f, 831.5f, 658.62f)
                quadTo(840f, 667.25f, 840f, 680f)
                lineTo(840f, 720f)
                quadTo(840f, 732.75f, 831.38f, 741.37f)
                quadTo(822.75f, 750f, 810f, 750f)
                lineTo(780f, 750f)
                lineTo(780f, 810f)
                quadTo(780f, 822.75f, 771.38f, 831.37f)
                quadTo(762.75f, 840f, 750f, 840f)
                lineTo(210f, 840f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 240f)
                lineTo(780f, 240f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                close()
                moveTo(301f, 300f)
                lineTo(319f, 360f)
                lineTo(641f, 360f)
                lineTo(659f, 300f)
                lineTo(301f, 300f)
                close()
                moveTo(319f, 420f)
                quadTo(299.5f, 420f, 283.75f, 408.37f)
                quadTo(268f, 396.75f, 262f, 378f)
                lineTo(237f, 300f)
                lineTo(180f, 300f)
                quadTo(155.25f, 300f, 137.63f, 282.37f)
                quadTo(120f, 264.75f, 120f, 240f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 240f)
                quadTo(840f, 264.75f, 822.38f, 282.37f)
                quadTo(804.75f, 300f, 780f, 300f)
                lineTo(723f, 300f)
                lineTo(693f, 381f)
                quadTo(686.07f, 398.25f, 670.66f, 409.12f)
                quadTo(655.26f, 420f, 636f, 420f)
                lineTo(319f, 420f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 240f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _DetectorBattery!!
    }

@Suppress("ObjectPropertyName")
private var _DetectorBattery: ImageVector? = null
