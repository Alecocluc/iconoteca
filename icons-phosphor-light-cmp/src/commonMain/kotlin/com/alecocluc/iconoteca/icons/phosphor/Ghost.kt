package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Ghost: ImageVector
    get() {
        if (_Ghost != null) {
            return _Ghost!!
        }
        _Ghost = ImageVector.Builder(
            name = "Ghost",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 116f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 110f, 116f)
                close()
                moveToRelative(46f, -10f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 156f, 106f)
                close()
                moveToRelative(66f, 14f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, -9.8f, 4.64f)
                lineToRelative(-25.53f, -20.89f)
                lineToRelative(-25.54f, 20.89f)
                arcToRelative(6f, 6f, 0f, false, true, -7.6f, 0f)
                lineTo(128f, 199.75f)
                lineToRelative(-25.53f, 20.89f)
                arcToRelative(6f, 6f, 0f, false, true, -7.6f, 0f)
                lineTo(69.33f, 199.75f)
                lineTo(43.8f, 220.64f)
                arcTo(6f, 6f, 0f, false, true, 34f, 216f)
                verticalLineTo(120f)
                arcToRelative(94f, 94f, 0f, false, true, 188f, 0f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(82f, 82f, 0f, false, false, -164f, 0f)
                verticalLineToRelative(83.34f)
                lineToRelative(19.53f, -16f)
                arcToRelative(6f, 6f, 0f, false, true, 7.6f, 0f)
                lineToRelative(25.54f, 20.89f)
                lineToRelative(25.53f, -20.89f)
                arcToRelative(6f, 6f, 0f, false, true, 7.6f, 0f)
                lineToRelative(25.53f, 20.89f)
                lineToRelative(25.54f, -20.89f)
                arcToRelative(6f, 6f, 0f, false, true, 7.6f, 0f)
                lineToRelative(19.53f, 16f)
                close()
            }
        }.build()
        return _Ghost!!
    }

@Suppress("ObjectPropertyName")
private var _Ghost: ImageVector? = null
