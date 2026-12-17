package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ScribbleLoop: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(100.6f, 208f)
                curveToRelative(-64f, 0f, -64f, -96f, 32f, -96f)
                arcToRelative(134.44f, 134.44f, 0f, false, true, 44.73f, 7.83f)
                horizontalLineToRelative(0f)
                curveTo(179f, 162.36f, 151.88f, 208f, 100.6f, 208f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245.93f, 154.63f)
                curveToRelative(-1.32f, -1.46f, -24.09f, -26.22f, -61f, -40.56f)
                curveToRelative(-1.72f, -18.42f, -8.46f, -35.17f, -19.41f, -47.92f)
                curveTo(150.87f, 49f, 129.58f, 40f, 104f, 40f)
                curveTo(52.48f, 40f, 18.89f, 86.18f, 17.49f, 88.15f)
                arcToRelative(8f, 8f, 0f, false, false, 13f, 9.31f)
                curveTo(30.8f, 97.05f, 60.81f, 56f, 104f, 56f)
                curveToRelative(20.77f, 0f, 37.86f, 7.11f, 49.41f, 20.57f)
                curveToRelative(7.42f, 8.64f, 12.44f, 19.69f, 14.67f, 32f)
                arcTo(140.87f, 140.87f, 0f, false, false, 132.6f, 104f)
                curveToRelative(-26.06f, 0f, -47.93f, 6.81f, -63.26f, 19.69f)
                curveTo(55.78f, 135.09f, 48f, 151f, 48f, 167.25f)
                arcTo(47.59f, 47.59f, 0f, false, false, 61.87f, 201.3f)
                curveToRelative(9.66f, 9.62f, 23.06f, 14.7f, 38.73f, 14.7f)
                curveToRelative(51.81f, 0f, 81.18f, -42.13f, 84.49f, -84.42f)
                arcToRelative(161.43f, 161.43f, 0f, false, true, 49f, 33.79f)
                arcToRelative(8f, 8f, 0f, true, false, 11.86f, -10.74f)
                close()
                moveToRelative(-94.46f, 21.64f)
                curveTo(142.64f, 187.09f, 126.66f, 200f, 100.6f, 200f)
                curveTo(75.32f, 200f, 64f, 183.55f, 64f, 167.25f)
                curveTo(64f, 144.49f, 85.47f, 120f, 132.6f, 120f)
                arcToRelative(124.34f, 124.34f, 0f, false, true, 36.78f, 5.68f)
                curveTo(168.93f, 144.44f, 162.46f, 162.78f, 151.47f, 176.27f)
                close()
            }
        }.build()
        return _ScribbleLoop!!
    }

@Suppress("ObjectPropertyName")
private var _ScribbleLoop: ImageVector? = null
