package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VolumeMute: ImageVector
    get() {
        if (_VolumeMute != null) {
            return _VolumeMute!!
        }
        _VolumeMute = ImageVector.Builder(
            name = "VolumeMute",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 600f)
                lineTo(310f, 600f)
                quadTo(297f, 600f, 288.5f, 591.5f)
                quadTo(280f, 583f, 280f, 570f)
                lineTo(280f, 390f)
                quadTo(280f, 377f, 288.5f, 368.5f)
                quadTo(297f, 360f, 310f, 360f)
                lineTo(440f, 360f)
                lineTo(589f, 211f)
                quadTo(603f, 197f, 621.5f, 204.5f)
                quadTo(640f, 212f, 640f, 232f)
                lineTo(640f, 728f)
                quadTo(640f, 748f, 621.5f, 755.5f)
                quadTo(603f, 763f, 589f, 749f)
                lineTo(440f, 600f)
                close()
                moveTo(340f, 540f)
                lineTo(467f, 540f)
                lineTo(580f, 649f)
                lineTo(580f, 312f)
                lineTo(467f, 420f)
                lineTo(340f, 420f)
                lineTo(340f, 540f)
                close()
                moveTo(459f, 480f)
                close()
            }
        }.build()
        return _VolumeMute!!
    }

@Suppress("ObjectPropertyName")
private var _VolumeMute: ImageVector? = null
