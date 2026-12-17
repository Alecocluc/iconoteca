package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CloudSlash: ImageVector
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
                moveTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineTo(86.16f, 87.93f)
                quadToRelative(-1.38f, 2.55f, -2.59f, 5.19f)
                arcTo(60f, 60f, 0f, true, false, 72f, 212f)
                horizontalLineToRelative(88f)
                arcToRelative(83.19f, 83.19f, 0f, false, false, 32.88f, -6.69f)
                lineTo(205f, 218.69f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveTo(160f, 204f)
                horizontalLineTo(72f)
                arcToRelative(52f, 52f, 0f, false, true, 0f, -104f)
                arcToRelative(52.92f, 52.92f, 0f, false, true, 8.54f, 0.72f)
                arcTo(84.21f, 84.21f, 0f, false, false, 76f, 128f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(76f, 76f, 0f, false, true, 7.9f, -33.76f)
                lineTo(187.13f, 199f)
                arcTo(75.37f, 75.37f, 0f, false, true, 160f, 204f)
                close()
                moveToRelative(84f, -76f)
                arcToRelative(83.86f, 83.86f, 0f, false, true, -21.34f, 55.94f)
                arcToRelative(4f, 4f, 0f, true, true, -6f, -5.33f)
                arcTo(76f, 76f, 0f, false, false, 115f, 66.75f)
                arcToRelative(4f, 4f, 0f, false, true, -4.74f, -6.45f)
                arcTo(84f, 84f, 0f, false, true, 244f, 128f)
                close()
            }
        }.build()
        return _CloudSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSlash: ImageVector? = null
