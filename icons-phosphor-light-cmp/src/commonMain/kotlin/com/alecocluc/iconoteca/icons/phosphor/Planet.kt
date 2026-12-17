package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Planet: ImageVector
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
                moveTo(243.39f, 61.68f)
                curveToRelative(-7.24f, -12.48f, -27f, -15f, -57.24f, -7.49f)
                arcTo(93.92f, 93.92f, 0f, false, false, 34.05f, 128f)
                arcToRelative(94.5f, 94.5f, 0f, false, false, 0.9f, 13f)
                curveToRelative(-21.86f, 22.38f, -29.56f, 40.78f, -22.29f, 53.32f)
                curveToRelative(4.5f, 7.76f, 14f, 11.69f, 27.86f, 11.69f)
                arcToRelative(116.38f, 116.38f, 0f, false, false, 25f, -3.16f)
                curveToRelative(1.45f, -0.32f, 2.92f, -0.68f, 4.41f, -1f)
                arcToRelative(93.95f, 93.95f, 0f, false, false, 151.19f, -86.89f)
                curveToRelative(12.65f, -13f, 21.11f, -25.32f, 23.86f, -35.6f)
                curveTo(246.76f, 72.53f, 246.24f, 66.59f, 243.39f, 61.68f)
                close()
                moveTo(128f, 46f)
                arcToRelative(82.12f, 82.12f, 0f, false, true, 80.19f, 64.94f)
                curveToRelative(-16f, 15.3f, -38.14f, 31.67f, -63.3f, 46.12f)
                curveTo(117.49f, 172.82f, 92.79f, 183f, 72.85f, 188.6f)
                arcTo(82f, 82f, 0f, false, true, 128f, 46f)
                close()
                moveTo(23f, 188.3f)
                curveToRelative(-3.52f, -6.07f, 2.31f, -18.56f, 15f, -33f)
                arcToRelative(94f, 94f, 0f, false, false, 21.07f, 36.62f)
                curveTo(39.42f, 195.74f, 26.39f, 194.08f, 23f, 188.3f)
                close()
                moveTo(128f, 210f)
                arcToRelative(81.41f, 81.41f, 0f, false, true, -43.35f, -12.45f)
                curveToRelative(20.68f, -6.71f, 43.56f, -17.06f, 66.22f, -30.08f)
                curveToRelative(22.83f, -13.12f, 43.13f, -27.67f, 59.05f, -41.91f)
                curveToRelative(0f, 0.81f, 0.06f, 1.62f, 0.06f, 2.44f)
                arcTo(82.08f, 82.08f, 0f, false, true, 128f, 210f)
                close()
                moveTo(233.35f, 76.21f)
                curveToRelative(-1.88f, 7f, -7.28f, 15.49f, -15.36f, 24.61f)
                arcToRelative(93.92f, 93.92f, 0f, false, false, -21.1f, -36.7f)
                curveToRelative(15.82f, -3.05f, 32f, -3.49f, 36.12f, 3.58f)
                curveTo(234.2f, 69.75f, 234.31f, 72.62f, 233.35f, 76.21f)
                close()
            }
        }.build()
        return _Planet!!
    }

@Suppress("ObjectPropertyName")
private var _Planet: ImageVector? = null
