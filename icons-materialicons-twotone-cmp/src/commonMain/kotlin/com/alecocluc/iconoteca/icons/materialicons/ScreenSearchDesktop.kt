package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ScreenSearchDesktop: ImageVector
    get() {
        if (_ScreenSearchDesktop != null) {
            return _ScreenSearchDesktop!!
        }
        _ScreenSearchDesktop = ImageVector.Builder(
            name = "ScreenSearchDesktop",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(20f, 5f)
                horizontalLineTo(4f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(16f)
                verticalLineTo(5f)
                close()
                moveToRelative(-4.53f, 10.03f)
                lineToRelative(-2.09f, -2.09f)
                curveToRelative(-1.35f, 0.87f, -3.17f, 0.71f, -4.36f, -0.47f)
                curveToRelative(-1.37f, -1.37f, -1.37f, -3.58f, 0f, -4.95f)
                reflectiveCurveToRelative(3.58f, -1.37f, 4.95f, 0f)
                curveToRelative(1.18f, 1.18f, 1.34f, 3f, 0.47f, 4.36f)
                lineToRelative(2.09f, 2.09f)
                lineToRelative(-1.06f, 1.06f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 18f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 1.99f, -0.9f, 1.99f, -2f)
                lineTo(22f, 5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveTo(4f, 5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(11f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                close()
                moveTo(1f, 19f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(2f)
                horizontalLineTo(1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.97f, 7.53f)
                curveToRelative(-1.37f, -1.37f, -3.58f, -1.37f, -4.95f, 0f)
                reflectiveCurveToRelative(-1.37f, 3.58f, 0f, 4.95f)
                curveToRelative(1.18f, 1.18f, 3f, 1.34f, 4.36f, 0.47f)
                lineToRelative(2.09f, 2.09f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(-2.09f, -2.09f)
                curveToRelative(0.87f, -1.36f, 0.72f, -3.18f, -0.47f, -4.36f)
                close()
                moveToRelative(-1.06f, 3.88f)
                curveToRelative(-0.78f, 0.78f, -2.05f, 0.78f, -2.83f, 0f)
                curveToRelative(-0.78f, -0.78f, -0.78f, -2.05f, 0f, -2.83f)
                reflectiveCurveToRelative(2.05f, -0.78f, 2.83f, 0f)
                curveToRelative(0.78f, 0.79f, 0.78f, 2.05f, 0f, 2.83f)
                close()
            }
        }.build()
        return _ScreenSearchDesktop!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenSearchDesktop: ImageVector? = null
