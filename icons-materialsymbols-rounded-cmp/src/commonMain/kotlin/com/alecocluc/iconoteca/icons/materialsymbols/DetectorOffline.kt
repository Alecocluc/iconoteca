package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DetectorOffline: ImageVector
    get() {
        if (_DetectorOffline != null) {
            return _DetectorOffline!!
        }
        _DetectorOffline = ImageVector.Builder(
            name = "DetectorOffline",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 736f)
                lineTo(397f, 819f)
                quadTo(388f, 828f, 376f, 828f)
                quadTo(364f, 828f, 355f, 819f)
                quadTo(346f, 810f, 346f, 798f)
                quadTo(346f, 786f, 355f, 777f)
                lineTo(438f, 694f)
                lineTo(355f, 611f)
                quadTo(346f, 602f, 346f, 590f)
                quadTo(346f, 578f, 355f, 569f)
                quadTo(364f, 560f, 376f, 560f)
                quadTo(388f, 560f, 397f, 569f)
                lineTo(480f, 652f)
                lineTo(563f, 569f)
                quadTo(572f, 560f, 584f, 560f)
                quadTo(596f, 560f, 605f, 569f)
                quadTo(614f, 578f, 614f, 590f)
                quadTo(614f, 602f, 605f, 611f)
                lineTo(522f, 694f)
                lineTo(605f, 777f)
                quadTo(614f, 786f, 614f, 798f)
                quadTo(614f, 810f, 605f, 819f)
                quadTo(596f, 828f, 584f, 828f)
                quadTo(572f, 828f, 563f, 819f)
                lineTo(480f, 736f)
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
                quadTo(299f, 420f, 283.5f, 408.5f)
                quadTo(268f, 397f, 262f, 378f)
                lineTo(237f, 300f)
                lineTo(180f, 300f)
                quadTo(155f, 300f, 137.5f, 282.5f)
                quadTo(120f, 265f, 120f, 240f)
                lineTo(120f, 180f)
                quadTo(120f, 155f, 137.5f, 137.5f)
                quadTo(155f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(805f, 120f, 822.5f, 137.5f)
                quadTo(840f, 155f, 840f, 180f)
                lineTo(840f, 240f)
                quadTo(840f, 265f, 822.5f, 282.5f)
                quadTo(805f, 300f, 780f, 300f)
                lineTo(723f, 300f)
                lineTo(693f, 381f)
                quadTo(686f, 398f, 670.5f, 409f)
                quadTo(655f, 420f, 636f, 420f)
                lineTo(319f, 420f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 240f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _DetectorOffline!!
    }

@Suppress("ObjectPropertyName")
private var _DetectorOffline: ImageVector? = null
