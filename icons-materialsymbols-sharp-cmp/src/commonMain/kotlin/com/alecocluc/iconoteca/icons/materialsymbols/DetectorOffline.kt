package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DetectorOffline: ImageVector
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
                moveTo(275f, 420f)
                lineTo(237f, 300f)
                lineTo(120f, 300f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 300f)
                lineTo(723f, 300f)
                lineTo(679f, 420f)
                lineTo(275f, 420f)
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
