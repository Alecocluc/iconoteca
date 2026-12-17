package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AirTrafficControl: ImageVector
    get() {
        if (_AirTrafficControl != null) {
            return _AirTrafficControl!!
        }
        _AirTrafficControl = ImageVector.Builder(
            name = "AirTrafficControl",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.38f, 60.52f)
                arcTo(20f, 20f, 0f, false, false, 216f, 52f)
                horizontalLineTo(140f)
                verticalLineTo(28f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(12f)
                verticalLineTo(52f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 21.2f, 78.83f)
                lineToRelative(26.19f, 72f)
                arcTo(20.06f, 20.06f, 0f, false, false, 66.18f, 164f)
                horizontalLineTo(92f)
                verticalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(164f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(164f)
                horizontalLineToRelative(25.82f)
                arcToRelative(20.06f, 20.06f, 0f, false, false, 18.79f, -13.17f)
                lineToRelative(26.19f, -72f)
                arcTo(20f, 20f, 0f, false, false, 232.38f, 60.52f)
                close()
                moveTo(114f, 140f)
                lineTo(102.38f, 76f)
                horizontalLineToRelative(51.24f)
                lineTo(142f, 140f)
                close()
                moveTo(45.71f, 76f)
                horizontalLineTo(78f)
                lineToRelative(11.64f, 64f)
                horizontalLineTo(69f)
                close()
                moveTo(187f, 140f)
                horizontalLineTo(166.38f)
                lineTo(178f, 76f)
                horizontalLineToRelative(32.27f)
                close()
            }
        }.build()
        return _AirTrafficControl!!
    }

@Suppress("ObjectPropertyName")
private var _AirTrafficControl: ImageVector? = null
