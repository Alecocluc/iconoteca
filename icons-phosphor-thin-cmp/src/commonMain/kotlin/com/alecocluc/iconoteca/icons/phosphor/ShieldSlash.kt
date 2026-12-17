package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShieldSlash: ImageVector
    get() {
        if (_ShieldSlash != null) {
            return _ShieldSlash!!
        }
        _ShieldSlash = ImageVector.Builder(
            name = "ShieldSlash",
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
                lineToRelative(1.31f, 1.44f)
                arcTo(12f, 12f, 0f, false, false, 36f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 86.88f, 73.54f, 115.7f, 88.28f, 120.59f)
                arcToRelative(11.47f, 11.47f, 0f, false, false, 7.44f, 0f)
                curveToRelative(7.82f, -2.59f, 34.16f, -12.64f, 55.95f, -35.8f)
                lineTo(205f, 218.69f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveToRelative(78.23f, 190.48f)
                arcToRelative(3.51f, 3.51f, 0f, false, true, -2.39f, 0f)
                curveTo(113f, 223.2f, 44f, 196.17f, 44f, 114.79f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(5.5f)
                lineTo(182.27f, 193.65f)
                curveTo(161.69f, 215.77f, 136.61f, 225.33f, 129.19f, 227.79f)
                close()
                moveTo(220f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 19.1f, -3.62f, 36.81f, -10.75f, 52.65f)
                arcToRelative(4f, 4f, 0f, false, true, -7.29f, -3.29f)
                curveToRelative(6.66f, -14.79f, 10f, -31.4f, 10f, -49.36f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(98.52f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, -8f)
                horizontalLineTo(208f)
                arcTo(12f, 12f, 0f, false, true, 220f, 56f)
                close()
            }
        }.build()
        return _ShieldSlash!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldSlash: ImageVector? = null
