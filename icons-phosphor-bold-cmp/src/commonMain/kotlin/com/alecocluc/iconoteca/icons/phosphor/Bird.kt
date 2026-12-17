package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bird: ImageVector
    get() {
        if (_Bird != null) {
            return _Bird!!
        }
        _Bird = ImageVector.Builder(
            name = "Bird",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 72f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 72f)
                close()
                moveToRelative(68f, 8f)
                arcToRelative(12f, 12f, 0f, false, true, -5.34f, 10f)
                lineTo(220f, 102.42f)
                verticalLineTo(120f)
                arcTo(108.12f, 108.12f, 0f, false, true, 112f, 228f)
                horizontalLineTo(12f)
                arcToRelative(12f, 12f, 0f, false, true, -9.52f, -19.3f)
                lineTo(92f, 91.93f)
                verticalLineTo(76f)
                arcTo(64f, 64f, 0f, false, true, 216.58f, 55.29f)
                lineTo(238.66f, 70f)
                arcTo(12f, 12f, 0f, false, true, 244f, 80f)
                close()
                moveToRelative(-33.63f, 0f)
                lineToRelative(-10.69f, -7.13f)
                arcToRelative(11.94f, 11.94f, 0f, false, true, -5f, -7f)
                arcTo(40f, 40f, 0f, false, false, 116f, 76f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, -2.48f, 7.3f)
                lineTo(36.32f, 204f)
                horizontalLineTo(112f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, 84f, -84f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 5.34f, -10f)
                close()
                moveToRelative(-81.74f, 46.48f)
                arcToRelative(12f, 12f, 0f, false, false, -16.82f, 2.22f)
                lineToRelative(-30.67f, 40f)
                arcToRelative(12f, 12f, 0f, false, false, 19f, 14.6f)
                lineToRelative(30.67f, -40f)
                arcTo(12f, 12f, 0f, false, false, 128.63f, 126.48f)
                close()
            }
        }.build()
        return _Bird!!
    }

@Suppress("ObjectPropertyName")
private var _Bird: ImageVector? = null
