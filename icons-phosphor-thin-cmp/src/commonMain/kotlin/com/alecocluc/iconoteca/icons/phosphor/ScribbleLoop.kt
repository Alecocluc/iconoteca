package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ScribbleLoop: ImageVector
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
                moveTo(243f, 157.32f)
                curveToRelative(-1.32f, -1.46f, -24.47f, -26.63f, -61.79f, -40.43f)
                curveToRelative(-1.26f, -18.56f, -7.78f, -35.45f, -18.66f, -48.13f)
                curveTo(148.62f, 52.56f, 128.38f, 44f, 104f, 44f)
                curveTo(54.51f, 44f, 22.1f, 88.58f, 20.74f, 90.48f)
                arcToRelative(4f, 4f, 0f, false, false, 6.51f, 4.65f)
                curveTo(27.56f, 94.7f, 58.68f, 52f, 104f, 52f)
                curveToRelative(22f, 0f, 40.11f, 7.6f, 52.45f, 22f)
                curveToRelative(9.11f, 10.61f, 14.81f, 24.62f, 16.46f, 40.13f)
                arcTo(137.84f, 137.84f, 0f, false, false, 132.6f, 108f)
                curveToRelative(-25.1f, 0f, -46.09f, 6.48f, -60.69f, 18.75f)
                curveTo(59.26f, 137.39f, 52f, 152.15f, 52f, 167.25f)
                arcToRelative(43.64f, 43.64f, 0f, false, false, 12.69f, 31.22f)
                curveTo(73.59f, 207.32f, 86f, 212f, 100.6f, 212f)
                curveToRelative(51.63f, 0f, 79.87f, -44.08f, 80.78f, -86.32f)
                curveToRelative(34.07f, 13.58f, 55.36f, 36.67f, 55.65f, 37f)
                arcToRelative(4f, 4f, 0f, true, false, 5.94f, -5.36f)
                close()
                moveToRelative(-88.4f, 21.47f)
                curveToRelative(-9.37f, 11.5f, -26.34f, 25.21f, -54f, 25.21f)
                curveTo(72.71f, 204f, 60f, 185f, 60f, 167.25f)
                curveTo(60f, 142.57f, 82.72f, 116f, 132.6f, 116f)
                arcToRelative(129.23f, 129.23f, 0f, false, true, 40.8f, 6.77f)
                verticalLineToRelative(0.81f)
                curveTo(173.4f, 144f, 166.54f, 164.1f, 154.57f, 178.79f)
                close()
            }
        }.build()
        return _ScribbleLoop!!
    }

@Suppress("ObjectPropertyName")
private var _ScribbleLoop: ImageVector? = null
