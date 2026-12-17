package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.KeyOff: ImageVector
    get() {
        if (_KeyOff != null) {
            return _KeyOff!!
        }
        _KeyOff = ImageVector.Builder(
            name = "KeyOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(10.7f, 13.53f)
                lineToRelative(-1.71f, -1.71f)
                curveToRelative(0.01f, 0.06f, 0.01f, 0.12f, 0.01f, 0.18f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                curveToRelative(0.06f, 0f, 0.12f, 0f, 0.18f, 0.01f)
                lineTo(5.47f, 8.3f)
                curveTo(4.02f, 8.9f, 3f, 10.33f, 3f, 12f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                curveToRelative(1.67f, 0f, 3.1f, -1.02f, 3.7f, -2.47f)
                close()
                moveToRelative(5.56f, -0.1f)
                lineToRelative(1.24f, -0.93f)
                lineToRelative(1.81f, 1.36f)
                lineTo(21.17f, 12f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(-6.34f)
                lineToRelative(2.43f, 2.43f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.7f, 13.53f)
                lineToRelative(-1.71f, -1.71f)
                curveToRelative(0.01f, 0.06f, 0.01f, 0.12f, 0.01f, 0.18f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                curveToRelative(0.06f, 0f, 0.12f, 0f, 0.18f, 0.01f)
                lineTo(5.47f, 8.3f)
                curveTo(4.02f, 8.9f, 3f, 10.33f, 3f, 12f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                curveToRelative(1.67f, 0f, 3.1f, -1.02f, 3.7f, -2.47f)
                close()
                moveToRelative(1.49f, 1.49f)
                arcTo(6.012f, 6.012f, 0f, false, true, 7f, 18f)
                curveToRelative(-3.31f, 0f, -6f, -2.69f, -6f, -6f)
                curveToRelative(0f, -2.21f, 1.2f, -4.15f, 2.98f, -5.19f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-7.58f, -7.58f)
                close()
                moveToRelative(4.07f, -1.59f)
                lineToRelative(1.24f, -0.93f)
                lineToRelative(1.81f, 1.36f)
                lineTo(21.17f, 12f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(-6.34f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(21f)
                lineToRelative(3f, 3f)
                lineToRelative(-4.5f, 4.5f)
                lineToRelative(-0.69f, -0.51f)
                lineToRelative(-2.55f, -2.56f)
                close()
            }
        }.build()
        return _KeyOff!!
    }

@Suppress("ObjectPropertyName")
private var _KeyOff: ImageVector? = null
