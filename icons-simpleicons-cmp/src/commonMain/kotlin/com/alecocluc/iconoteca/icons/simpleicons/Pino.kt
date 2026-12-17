package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pino: ImageVector
    get() {
        if (_Pino != null) {
            return _Pino!!
        }
        _Pino = ImageVector.Builder(
            name = "Pino",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.225f, 5.555f)
                lineToRelative(2.789f, 5.472f)
                lineToRelative(2.756f, -5.505f)
                lineTo(11.999f, 0f)
                moveTo(1.979f, 20.123f)
                horizontalLineToRelative(13.769f)
                verticalLineToRelative(-0.037f)
                lineTo(8.862f, 6.29f)
                moveToRelative(3.524f, 5.522f)
                lineToRelative(4.131f, 8.311f)
                horizontalLineToRelative(5.505f)
                lineTo(15.137f, 6.291f)
                moveTo(4.5f, 24f)
                horizontalLineToRelative(14.87f)
                lineToRelative(-1.554f, -3.188f)
                horizontalLineTo(6.056f)
            }
        }.build()
        return _Pino!!
    }

@Suppress("ObjectPropertyName")
private var _Pino: ImageVector? = null
