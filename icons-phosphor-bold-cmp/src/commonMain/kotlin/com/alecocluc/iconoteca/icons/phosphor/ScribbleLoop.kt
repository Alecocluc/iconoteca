package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ScribbleLoop: ImageVector
    get() {
        if (_ScribbleLoop != null) {
            return _ScribbleLoop!!
        }
        _ScribbleLoop = ImageVector.Builder(
            name = "ScribbleLoop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248.9f, 152f)
                curveToRelative(-1.33f, -1.47f, -23.75f, -25.85f, -60.21f, -40.69f)
                curveToRelative(-2.15f, -18.28f, -9.1f, -34.9f, -20.1f, -47.71f)
                curveTo(153.12f, 45.52f, 130.79f, 36f, 104f, 36f)
                curveTo(50.44f, 36f, 15.69f, 83.79f, 14.24f, 85.82f)
                arcToRelative(12f, 12f, 0f, false, false, 19.53f, 14f)
                curveTo(34.05f, 99.38f, 62.65f, 60f, 104f, 60f)
                curveToRelative(19.85f, 0f, 35.45f, 6.45f, 46.38f, 19.18f)
                arcToRelative(61.35f, 61.35f, 0f, false, true, 12.4f, 24f)
                arcTo(143.6f, 143.6f, 0f, false, false, 132.61f, 100f)
                curveToRelative(-27f, 0f, -49.79f, 7.13f, -65.85f, 20.63f)
                curveTo(52.3f, 132.79f, 44f, 149.78f, 44f, 167.25f)
                curveTo(44f, 193.46f, 63.44f, 220f, 100.61f, 220f)
                curveToRelative(51.93f, 0f, 82.34f, -40.28f, 87.87f, -82.43f)
                arcToRelative(156.46f, 156.46f, 0f, false, true, 42.62f, 30.48f)
                arcTo(12f, 12f, 0f, true, false, 248.9f, 152f)
                close()
                moveTo(148.37f, 173.74f)
                curveTo(140.09f, 183.9f, 125.09f, 196f, 100.61f, 196f)
                curveTo(78.08f, 196f, 68f, 181.56f, 68f, 167.25f)
                curveTo(68f, 146.42f, 88.22f, 124f, 132.61f, 124f)
                arcToRelative(119.85f, 119.85f, 0f, false, true, 32.64f, 4.62f)
                curveTo(164.24f, 145.44f, 158.21f, 161.66f, 148.37f, 173.74f)
                close()
            }
        }.build()
        return _ScribbleLoop!!
    }

@Suppress("ObjectPropertyName")
private var _ScribbleLoop: ImageVector? = null
