package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ScreenSearchDesktop: ImageVector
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
                moveTo(1f, 19f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(2f)
                horizontalLineTo(1f)
                close()
                moveTo(22f, 3f)
                horizontalLineTo(2f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(19.99f)
                lineTo(22f, 3f)
                close()
                moveToRelative(-6.53f, 12.03f)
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
