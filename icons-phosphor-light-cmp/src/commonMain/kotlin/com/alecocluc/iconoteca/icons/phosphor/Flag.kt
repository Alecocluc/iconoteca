package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Flag: ImageVector
    get() {
        if (_Flag != null) {
            return _Flag!!
        }
        _Flag = ImageVector.Builder(
            name = "Flag",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(36.08f, 43.37f)
                arcTo(6f, 6f, 0f, false, false, 34f, 47.9f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(170.78f)
                curveToRelative(28.08f, -22.79f, 51.88f, -11f, 79.34f, 2.57f)
                curveToRelative(16.12f, 8f, 33.49f, 16.58f, 52f, 16.58f)
                curveToRelative(13.57f, 0f, 27.76f, -4.6f, 42.56f, -17.42f)
                arcTo(6f, 6f, 0f, false, false, 222f, 168f)
                verticalLineTo(47.9f)
                arcToRelative(6f, 6f, 0f, false, false, -9.93f, -4.54f)
                curveToRelative(-29f, 25.12f, -53.28f, 13.09f, -81.41f, -0.84f)
                curveTo(102.77f, 28.71f, 71f, 13.16f, 36.08f, 43.37f)
                close()
                moveTo(210f, 165.17f)
                curveToRelative(-28.08f, 22.8f, -51.88f, 11f, -79.34f, -2.58f)
                curveTo(105.4f, 150.08f, 77.09f, 136.07f, 46f, 156f)
                verticalLineTo(50.72f)
                curveToRelative(28.08f, -22.8f, 51.88f, -11f, 79.34f, 2.56f)
                curveTo(150.6f, 65.79f, 178.91f, 79.8f, 210f, 59.91f)
                close()
            }
        }.build()
        return _Flag!!
    }

@Suppress("ObjectPropertyName")
private var _Flag: ImageVector? = null
