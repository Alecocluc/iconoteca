package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DetectorOffline: ImageVector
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
                moveTo(376f, 840f)
                lineTo(334f, 798f)
                lineTo(438f, 694f)
                lineTo(334f, 590f)
                lineTo(376f, 548f)
                lineTo(480f, 652f)
                lineTo(584f, 548f)
                lineTo(626f, 590f)
                lineTo(522f, 694f)
                lineTo(626f, 798f)
                lineTo(584f, 840f)
                lineTo(480f, 736f)
                lineTo(376f, 840f)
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
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 240f)
                quadTo(840f, 265f, 822.38f, 282.5f)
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
        return _DetectorOffline!!
    }

@Suppress("ObjectPropertyName")
private var _DetectorOffline: ImageVector? = null
