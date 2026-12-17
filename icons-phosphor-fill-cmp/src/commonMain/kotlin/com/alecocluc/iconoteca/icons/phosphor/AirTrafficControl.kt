package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AirTrafficControl: ImageVector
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
                moveTo(229.11f, 62.82f)
                arcTo(16f, 16f, 0f, false, false, 216f, 56f)
                horizontalLineTo(136f)
                verticalLineTo(24f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                verticalLineTo(56f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 25f, 77.47f)
                lineToRelative(26.19f, 72f)
                arcToRelative(16f, 16f, 0f, false, false, 15f, 10.53f)
                horizontalLineTo(189.82f)
                arcToRelative(16f, 16f, 0f, false, false, 15f, -10.53f)
                lineToRelative(26.19f, -72f)
                arcTo(16f, 16f, 0f, false, false, 229.11f, 62.82f)
                close()
                moveTo(102.52f, 143.87f)
                arcToRelative(7.87f, 7.87f, 0f, false, true, -1.44f, 0.13f)
                arcToRelative(8f, 8f, 0f, false, true, -7.86f, -6.57f)
                lineTo(83f, 81.43f)
                arcToRelative(8f, 8f, 0f, false, true, 15.75f, -2.86f)
                lineToRelative(10.18f, 56f)
                arcTo(8f, 8f, 0f, false, true, 102.52f, 143.87f)
                close()
                moveTo(173f, 81.43f)
                lineToRelative(-10.19f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -7.86f, 6.57f)
                arcToRelative(7.87f, 7.87f, 0f, false, true, -1.44f, -0.13f)
                arcToRelative(8f, 8f, 0f, false, true, -6.44f, -9.3f)
                lineToRelative(10.18f, -56f)
                arcTo(8f, 8f, 0f, false, true, 173f, 81.43f)
                close()
                moveTo(160f, 180f)
                verticalLineToRelative(44f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(180f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(56f)
                arcTo(4f, 4f, 0f, false, true, 160f, 180f)
                close()
            }
        }.build()
        return _AirTrafficControl!!
    }

@Suppress("ObjectPropertyName")
private var _AirTrafficControl: ImageVector? = null
