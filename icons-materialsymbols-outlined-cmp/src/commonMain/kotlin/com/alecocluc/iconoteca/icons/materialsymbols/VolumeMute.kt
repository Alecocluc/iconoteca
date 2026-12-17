package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VolumeMute: ImageVector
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
                moveTo(280f, 600f)
                lineTo(280f, 360f)
                lineTo(440f, 360f)
                lineTo(640f, 160f)
                lineTo(640f, 800f)
                lineTo(440f, 600f)
                lineTo(280f, 600f)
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
