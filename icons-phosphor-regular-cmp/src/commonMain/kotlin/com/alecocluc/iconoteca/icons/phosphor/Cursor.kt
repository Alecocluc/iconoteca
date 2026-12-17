package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Cursor: ImageVector
    get() {
        if (_Cursor != null) {
            return _Cursor!!
        }
        _Cursor = ImageVector.Builder(
            name = "Cursor",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(169.64f, 134.33f)
                lineToRelative(44.77f, -19.46f)
                arcTo(16f, 16f, 0f, false, false, 213f, 85.07f)
                lineTo(52.92f, 32.8f)
                arcTo(15.95f, 15.95f, 0f, false, false, 32.8f, 52.92f)
                lineTo(85.07f, 213f)
                arcToRelative(15.82f, 15.82f, 0f, false, false, 14.41f, 11f)
                lineToRelative(0.78f, 0f)
                arcToRelative(15.84f, 15.84f, 0f, false, false, 14.61f, -9.59f)
                horizontalLineToRelative(0f)
                lineToRelative(19.46f, -44.77f)
                lineTo(184f, 219.31f)
                arcToRelative(16f, 16f, 0f, false, false, 22.63f, 0f)
                lineToRelative(12.68f, -12.68f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -22.63f)
                close()
                moveToRelative(-69.48f, 73.76f)
                lineToRelative(0.06f, -0.05f)
                close()
                moveToRelative(95.15f, -0.09f)
                lineToRelative(-49.67f, -49.67f)
                arcToRelative(16f, 16f, 0f, false, false, -26f, 4.93f)
                lineToRelative(-19.41f, 44.66f)
                lineTo(48f, 48f)
                lineToRelative(159.87f, 52.2f)
                lineToRelative(-44.65f, 19.42f)
                arcToRelative(16f, 16f, 0f, false, false, -4.93f, 26f)
                lineTo(208f, 195.31f)
                close()
            }
        }.build()
        return _Cursor!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor: ImageVector? = null
