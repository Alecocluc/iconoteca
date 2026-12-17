package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CloudSlash: ImageVector
    get() {
        if (_CloudSlash != null) {
            return _CloudSlash!!
        }
        _CloudSlash = ImageVector.Builder(
            name = "CloudSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(56.88f, 31.93f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineTo(71.79f, 84f)
                arcTo(68f, 68f, 0f, false, false, 72f, 220f)
                horizontalLineToRelative(88f)
                arcToRelative(91.26f, 91.26f, 0f, false, false, 30.66f, -5.24f)
                lineToRelative(8.46f, 9.31f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, -16.14f)
                close()
                moveTo(160f, 196f)
                horizontalLineTo(72f)
                arcToRelative(44f, 44f, 0f, false, true, -1.8f, -87.95f)
                arcTo(91.91f, 91.91f, 0f, false, false, 68f, 128f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcToRelative(68.22f, 68.22f, 0f, false, true, 2.66f, -18.84f)
                lineToRelative(77.88f, 85.67f)
                arcTo(68.67f, 68.67f, 0f, false, true, 160f, 196f)
                close()
                moveToRelative(92f, -68f)
                arcToRelative(91.32f, 91.32f, 0f, false, true, -17.53f, 54f)
                arcToRelative(12f, 12f, 0f, true, true, -19.41f, -14.11f)
                arcToRelative(68f, 68f, 0f, false, false, -89.57f, -98.53f)
                arcToRelative(12f, 12f, 0f, false, true, -12.2f, -20.66f)
                arcTo(92f, 92f, 0f, false, true, 252f, 128f)
                close()
            }
        }.build()
        return _CloudSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSlash: ImageVector? = null
