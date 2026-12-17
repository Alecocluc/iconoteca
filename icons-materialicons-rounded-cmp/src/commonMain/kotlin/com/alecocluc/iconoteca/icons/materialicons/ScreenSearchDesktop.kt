package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ScreenSearchDesktop: ImageVector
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
            ) {
                moveTo(22f, 19f)
                horizontalLineTo(2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(20f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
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
                moveToRelative(4.59f, -9.95f)
                arcToRelative(3.497f, 3.497f, 0f, false, true, 5.38f, -0.52f)
                curveToRelative(1.18f, 1.18f, 1.34f, 3f, 0.47f, 4.36f)
                lineTo(16f, 13.44f)
                curveToRelative(0.29f, 0.29f, 0.29f, 0.77f, 0f, 1.06f)
                curveToRelative(-0.29f, 0.29f, -0.77f, 0.29f, -1.06f, 0f)
                lineToRelative(-1.55f, -1.55f)
                curveToRelative(-1.57f, 1f, -3.76f, 0.64f, -4.87f, -1.11f)
                curveToRelative(-0.73f, -1.14f, -0.69f, -2.67f, 0.07f, -3.79f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 10f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
        }.build()
        return _ScreenSearchDesktop!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenSearchDesktop: ImageVector? = null
