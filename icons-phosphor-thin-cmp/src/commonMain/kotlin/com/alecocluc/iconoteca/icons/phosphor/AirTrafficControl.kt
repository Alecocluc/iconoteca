package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AirTrafficControl: ImageVector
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
                moveTo(225.83f, 65.11f)
                arcTo(12f, 12f, 0f, false, false, 216f, 60f)
                horizontalLineTo(132f)
                verticalLineTo(20f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(20f)
                verticalLineTo(60f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28.72f, 76.1f)
                lineToRelative(26.19f, 72f)
                arcTo(12f, 12f, 0f, false, false, 66.18f, 156f)
                horizontalLineTo(100f)
                verticalLineToRelative(68f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(156f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(68f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(156f)
                horizontalLineToRelative(33.82f)
                arcToRelative(12f, 12f, 0f, false, false, 11.27f, -7.9f)
                lineToRelative(26.19f, -72f)
                arcTo(12f, 12f, 0f, false, false, 225.83f, 65.11f)
                close()
                moveTo(107.34f, 148f)
                lineTo(92.79f, 68f)
                horizontalLineToRelative(70.42f)
                lineToRelative(-14.55f, 80f)
                close()
                moveToRelative(-44.92f, -2.63f)
                lineToRelative(-26.18f, -72f)
                arcTo(4f, 4f, 0f, false, true, 40f, 68f)
                horizontalLineTo(84.66f)
                lineTo(99.2f, 148f)
                horizontalLineToRelative(-33f)
                arcTo(4f, 4f, 0f, false, true, 62.42f, 145.37f)
                close()
                moveToRelative(157.34f, -72f)
                lineToRelative(-26.18f, 72f)
                arcToRelative(4f, 4f, 0f, false, true, -3.76f, 2.63f)
                horizontalLineToRelative(-33f)
                lineToRelative(14.55f, -80f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 3.76f, 5.37f)
                close()
            }
        }.build()
        return _AirTrafficControl!!
    }

@Suppress("ObjectPropertyName")
private var _AirTrafficControl: ImageVector? = null
