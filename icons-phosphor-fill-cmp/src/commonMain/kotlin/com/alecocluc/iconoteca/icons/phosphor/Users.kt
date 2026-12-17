package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Users: ImageVector
    get() {
        if (_Users != null) {
            return _Users!!
        }
        _Users = ImageVector.Builder(
            name = "Users",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164.47f, 195.63f)
                arcToRelative(8f, 8f, 0f, false, true, -6.7f, 12.37f)
                horizontalLineTo(10.23f)
                arcToRelative(8f, 8f, 0f, false, true, -6.7f, -12.37f)
                arcToRelative(95.83f, 95.83f, 0f, false, true, 47.22f, -37.71f)
                arcToRelative(60f, 60f, 0f, true, true, 66.5f, 0f)
                arcTo(95.83f, 95.83f, 0f, false, true, 164.47f, 195.63f)
                close()
                moveToRelative(87.91f, -0.15f)
                arcToRelative(95.87f, 95.87f, 0f, false, false, -47.13f, -37.56f)
                arcTo(60f, 60f, 0f, false, false, 144.7f, 54.59f)
                arcToRelative(4f, 4f, 0f, false, false, -1.33f, 6f)
                arcTo(75.83f, 75.83f, 0f, false, true, 147f, 150.53f)
                arcToRelative(4f, 4f, 0f, false, false, 1.07f, 5.53f)
                arcToRelative(112.32f, 112.32f, 0f, false, true, 29.85f, 30.83f)
                arcToRelative(23.92f, 23.92f, 0f, false, true, 3.65f, 16.47f)
                arcToRelative(4f, 4f, 0f, false, false, 3.95f, 4.64f)
                horizontalLineToRelative(60.3f)
                arcToRelative(8f, 8f, 0f, false, false, 7.73f, -5.93f)
                arcTo(8.22f, 8.22f, 0f, false, false, 252.38f, 195.48f)
                close()
            }
        }.build()
        return _Users!!
    }

@Suppress("ObjectPropertyName")
private var _Users: ImageVector? = null
