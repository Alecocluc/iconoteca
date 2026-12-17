package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WifiCalling: ImageVector
    get() {
        if (_WifiCalling != null) {
            return _WifiCalling!!
        }
        _WifiCalling = ImageVector.Builder(
            name = "WifiCalling",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4.95f)
                curveTo(21.79f, 4.78f, 19.67f, 3f, 16.5f, 3f)
                curveToRelative(-3.18f, 0f, -5.29f, 1.78f, -5.5f, 1.95f)
                lineTo(16.5f, 12f)
                lineTo(22f, 4.95f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.2f, 15.28f)
                lineToRelative(-2.54f, -0.29f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, -1.64f, 0.57f)
                lineToRelative(-1.84f, 1.84f)
                arcToRelative(15.045f, 15.045f, 0f, false, true, -6.59f, -6.59f)
                lineToRelative(1.85f, -1.85f)
                curveToRelative(0.43f, -0.43f, 0.64f, -1.04f, 0.57f, -1.64f)
                lineTo(8.72f, 4.8f)
                arcToRelative(2.001f, 2.001f, 0f, false, false, -1.99f, -1.77f)
                horizontalLineTo(5f)
                curveToRelative(-1.13f, 0f, -2.07f, 0.94f, -2f, 2.07f)
                curveToRelative(0.53f, 8.54f, 7.36f, 15.37f, 15.9f, 15.9f)
                curveToRelative(1.13f, 0.07f, 2.07f, -0.87f, 2.07f, -2f)
                verticalLineToRelative(-1.73f)
                curveToRelative(0f, -1.02f, -0.76f, -1.87f, -1.77f, -1.99f)
                close()
            }
        }.build()
        return _WifiCalling!!
    }

@Suppress("ObjectPropertyName")
private var _WifiCalling: ImageVector? = null
