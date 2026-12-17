package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShieldStar: ImageVector
    get() {
        if (_ShieldStar != null) {
            return _ShieldStar!!
        }
        _ShieldStar = ImageVector.Builder(
            name = "ShieldStar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(171.71f, 118.52f)
                arcToRelative(4f, 4f, 0f, false, true, -2.22f, 5.19f)
                lineToRelative(-35.16f, 14.07f)
                lineTo(155.2f, 165.6f)
                arcToRelative(4f, 4f, 0f, true, true, -6.4f, 4.8f)
                lineTo(128f, 142.67f)
                lineTo(107.2f, 170.4f)
                arcToRelative(4f, 4f, 0f, false, true, -6.4f, -4.8f)
                lineToRelative(20.87f, -27.82f)
                lineTo(86.51f, 123.71f)
                arcToRelative(4f, 4f, 0f, false, true, 3f, -7.42f)
                lineTo(124f, 130.09f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(34.09f)
                lineToRelative(34.51f, -13.8f)
                arcTo(4f, 4f, 0f, false, true, 171.71f, 118.52f)
                close()
                moveTo(220f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 86.88f, -73.54f, 115.7f, -88.28f, 120.59f)
                arcToRelative(11.47f, 11.47f, 0f, false, true, -7.44f, 0f)
                curveTo(109.54f, 230.49f, 36f, 201.67f, 36f, 114.79f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 48f, 44f)
                horizontalLineTo(208f)
                arcTo(12f, 12f, 0f, false, true, 220f, 56f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 81.38f, 69f, 108.41f, 82.8f, 113f)
                arcToRelative(3.51f, 3.51f, 0f, false, false, 2.39f, 0f)
                curveTo(143f, 223.2f, 212f, 196.17f, 212f, 114.79f)
                close()
            }
        }.build()
        return _ShieldStar!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldStar: ImageVector? = null
