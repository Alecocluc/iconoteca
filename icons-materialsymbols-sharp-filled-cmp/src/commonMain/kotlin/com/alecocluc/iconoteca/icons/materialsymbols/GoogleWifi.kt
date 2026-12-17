package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.GoogleWifi: ImageVector
    get() {
        if (_GoogleWifi != null) {
            return _GoogleWifi!!
        }
        _GoogleWifi = ImageVector.Builder(
            name = "GoogleWifi",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 410f)
                lineTo(119f, 160f)
                lineTo(840f, 160f)
                lineTo(857f, 410f)
                lineTo(104f, 410f)
                close()
                moveTo(198f, 800f)
                lineTo(187f, 770f)
                lineTo(81f, 770f)
                lineTo(100f, 470f)
                lineTo(860f, 470f)
                lineTo(879f, 770f)
                lineTo(773f, 770f)
                lineTo(762f, 800f)
                lineTo(198f, 800f)
                close()
            }
        }.build()
        return _GoogleWifi!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleWifi: ImageVector? = null
