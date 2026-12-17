package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Planet: ImageVector
    get() {
        if (_Planet != null) {
            return _Planet!!
        }
        _Planet = ImageVector.Builder(
            name = "Planet",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241.66f, 62.68f)
                curveToRelative(-6.73f, -11.58f, -26.58f, -13.8f, -56f, -6.3f)
                arcTo(92f, 92f, 0f, false, false, 37f, 141.7f)
                curveToRelative(-21.38f, 21.69f, -29.44f, 40f, -22.68f, 51.62f)
                curveToRelative(4.13f, 7.11f, 13f, 10.71f, 26f, 10.71f)
                arcTo(115.25f, 115.25f, 0f, false, false, 65f, 200.9f)
                curveToRelative(1.74f, -0.39f, 3.52f, -0.82f, 5.32f, -1.28f)
                arcTo(92f, 92f, 0f, false, false, 220f, 128f)
                arcToRelative(92.84f, 92.84f, 0f, false, false, -1f, -13.73f)
                curveToRelative(12.77f, -13f, 21.31f, -25.28f, 24f, -35.47f)
                curveTo(244.69f, 72.54f, 244.23f, 67.12f, 241.66f, 62.68f)
                close()
                moveTo(128f, 44f)
                arcToRelative(84.13f, 84.13f, 0f, false, true, 82.38f, 67.56f)
                curveToRelative(-16.17f, 15.69f, -38.8f, 32.48f, -64.49f, 47.24f)
                curveToRelative(-27.31f, 15.69f, -52.81f, 26.25f, -73.61f, 32f)
                arcTo(84f, 84f, 0f, false, true, 128f, 44f)
                close()
                moveTo(21.25f, 189.3f)
                curveTo(17f, 182f, 23.75f, 167.7f, 39f, 151.24f)
                arcTo(92f, 92f, 0f, false, false, 63f, 193.09f)
                curveTo(40.86f, 198f, 25.47f, 196.58f, 21.25f, 189.3f)
                close()
                moveTo(128f, 212f)
                arcToRelative(83.58f, 83.58f, 0f, false, true, -48f, -15.1f)
                curveToRelative(21.58f, -6.58f, 45.83f, -17.37f, 69.85f, -31.16f)
                curveToRelative(24.25f, -13.94f, 45.61f, -29.46f, 61.83f, -44.44f)
                curveToRelative(0.18f, 2.21f, 0.3f, 4.44f, 0.3f, 6.7f)
                arcTo(84.1f, 84.1f, 0f, false, true, 128f, 212f)
                close()
                moveTo(235.28f, 76.73f)
                curveToRelative(-2.13f, 8f, -8.58f, 17.65f, -18.25f, 28.06f)
                arcToRelative(92.07f, 92.07f, 0f, false, false, -24.12f, -41.92f)
                curveToRelative(21.85f, -4.82f, 37.59f, -3.46f, 41.83f, 3.83f)
                curveTo(236.2f, 69.23f, 236.39f, 72.6f, 235.28f, 76.73f)
                close()
            }
        }.build()
        return _Planet!!
    }

@Suppress("ObjectPropertyName")
private var _Planet: ImageVector? = null
