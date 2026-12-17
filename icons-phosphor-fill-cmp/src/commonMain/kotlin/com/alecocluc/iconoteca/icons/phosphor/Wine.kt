package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Wine: ImageVector
    get() {
        if (_Wine != null) {
            return _Wine!!
        }
        _Wine = ImageVector.Builder(
            name = "Wine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(205.33f, 95.67f)
                lineTo(183.56f, 21.74f)
                arcTo(8f, 8f, 0f, false, false, 175.89f, 16f)
                horizontalLineTo(80.11f)
                arcToRelative(8f, 8f, 0f, false, false, -7.67f, 5.74f)
                lineTo(50.67f, 95.67f)
                arcToRelative(63.46f, 63.46f, 0f, false, false, 17.42f, 64.67f)
                arcTo(87.41f, 87.41f, 0f, false, false, 120f, 183.63f)
                verticalLineTo(224f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(183.63f)
                arcToRelative(87.39f, 87.39f, 0f, false, false, 51.91f, -23.29f)
                arcTo(63.48f, 63.48f, 0f, false, false, 205.33f, 95.67f)
                close()
                moveTo(86.09f, 32f)
                horizontalLineToRelative(83.82f)
                lineTo(190f, 100.19f)
                curveToRelative(0.09f, 0.3f, 0.17f, 0.6f, 0.25f, 0.9f)
                curveToRelative(-21.42f, 7.68f, -45.54f, -1.6f, -58.63f, -8.23f)
                curveTo(106.43f, 80.11f, 86.43f, 78.49f, 71.68f, 80.93f)
                close()
            }
        }.build()
        return _Wine!!
    }

@Suppress("ObjectPropertyName")
private var _Wine: ImageVector? = null
