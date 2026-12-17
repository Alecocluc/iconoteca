package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Planet: ImageVector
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
                moveTo(248.59f, 58.67f)
                curveToRelative(-6.31f, -10.87f, -23f, -21.06f, -66.16f, -9.71f)
                arcTo(95.94f, 95.94f, 0f, false, false, 32f, 128f)
                quadToRelative(0f, 3.6f, 0.26f, 7.14f)
                curveTo(0.56f, 166.86f, 1.1f, 186.4f, 7.44f, 197.33f)
                curveTo(13.4f, 207.61f, 25.3f, 212f, 40.68f, 212f)
                curveToRelative(9.79f, 0f, 21f, -1.78f, 32.95f, -4.91f)
                arcTo(95.94f, 95.94f, 0f, false, false, 224f, 128f)
                curveToRelative(0f, -2.41f, -0.09f, -4.79f, -0.27f, -7.16f)
                curveToRelative(14.31f, -14.38f, 23.86f, -28.21f, 27f, -40f)
                curveTo(253.55f, 70.42f, 251.12f, 63f, 248.59f, 58.67f)
                close()
                moveTo(128f, 56f)
                arcToRelative(72.11f, 72.11f, 0f, false, true, 70.19f, 56f)
                curveTo(184f, 124.73f, 165f, 138.59f, 141.92f, 151.86f)
                curveToRelative(-21.74f, 12.49f, -43.55f, 22.36f, -63.09f, 28.65f)
                arcTo(72f, 72f, 0f, false, true, 128f, 56f)
                close()
                moveTo(28.19f, 185.29f)
                curveToRelative(-0.61f, -1.07f, -0.17f, -8.22f, 10.67f, -21.71f)
                arcTo(95.77f, 95.77f, 0f, false, false, 52.35f, 187f)
                curveTo(35.12f, 189.61f, 28.85f, 186.41f, 28.19f, 185.29f)
                close()
                moveTo(128f, 200f)
                arcToRelative(71.66f, 71.66f, 0f, false, true, -22.56f, -3.64f)
                arcToRelative(394.1f, 394.1f, 0f, false, false, 48.42f, -23.69f)
                arcTo(388.11f, 388.11f, 0f, false, false, 198.43f, 143f)
                arcTo(72.12f, 72.12f, 0f, false, true, 128f, 200f)
                close()
                moveTo(227.57f, 74.65f)
                curveToRelative(-1.28f, 4.78f, -4.81f, 10.87f, -10.39f, 17.8f)
                arcTo(95.74f, 95.74f, 0f, false, false, 203.68f, 69f)
                curveToRelative(15.83f, -2.37f, 23.17f, 0f, 24.15f, 1.71f)
                curveTo(228f, 71f, 228.21f, 72.28f, 227.57f, 74.65f)
                close()
            }
        }.build()
        return _Planet!!
    }

@Suppress("ObjectPropertyName")
private var _Planet: ImageVector? = null
