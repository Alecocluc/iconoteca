package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Waves: ImageVector
    get() {
        if (_Waves != null) {
            return _Waves!!
        }
        _Waves = ImageVector.Builder(
            name = "Waves",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(37.16f, 74.81f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.64f)
                curveTo(37.87f, 68.47f, 54.72f, 52f, 88f, 52f)
                curveToRelative(17.21f, 0f, 29.92f, 8.48f, 42.22f, 16.67f)
                curveTo(142f, 76.55f, 153.21f, 84f, 168f, 84f)
                curveToRelative(29.77f, 0f, 45f, -14.69f, 45.18f, -14.84f)
                arcToRelative(4f, 4f, 0f, false, true, 5.65f, 5.67f)
                curveTo(218.13f, 75.53f, 201.28f, 92f, 168f, 92f)
                curveToRelative(-17.21f, 0f, -29.92f, -8.48f, -42.22f, -16.67f)
                curveTo(114f, 67.45f, 102.79f, 60f, 88f, 60f)
                curveTo(58.23f, 60f, 43f, 74.69f, 42.82f, 74.84f)
                arcTo(4f, 4f, 0f, false, true, 37.16f, 74.81f)
                close()
                moveToRelative(176f, 50.35f)
                curveTo(213f, 125.31f, 197.77f, 140f, 168f, 140f)
                curveToRelative(-14.79f, 0f, -26f, -7.45f, -37.78f, -15.33f)
                curveTo(117.92f, 116.48f, 105.21f, 108f, 88f, 108f)
                curveToRelative(-33.28f, 0f, -50.13f, 16.47f, -50.83f, 17.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.65f, 5.67f)
                curveTo(43f, 130.69f, 58.23f, 116f, 88f, 116f)
                curveToRelative(14.79f, 0f, 26f, 7.45f, 37.78f, 15.33f)
                curveToRelative(12.3f, 8.19f, 25f, 16.67f, 42.22f, 16.67f)
                curveToRelative(33.28f, 0f, 50.13f, -16.47f, 50.83f, -17.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.65f, -5.67f)
                close()
                moveToRelative(0f, 56f)
                curveTo(213f, 181.31f, 197.77f, 196f, 168f, 196f)
                curveToRelative(-14.79f, 0f, -26f, -7.45f, -37.78f, -15.33f)
                curveTo(117.92f, 172.48f, 105.21f, 164f, 88f, 164f)
                curveToRelative(-33.28f, 0f, -50.13f, 16.47f, -50.83f, 17.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.65f, 5.67f)
                curveTo(43f, 186.69f, 58.23f, 172f, 88f, 172f)
                curveToRelative(14.79f, 0f, 26f, 7.45f, 37.78f, 15.33f)
                curveToRelative(12.3f, 8.19f, 25f, 16.67f, 42.22f, 16.67f)
                curveToRelative(33.28f, 0f, 50.13f, -16.47f, 50.83f, -17.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.65f, -5.67f)
                close()
            }
        }.build()
        return _Waves!!
    }

@Suppress("ObjectPropertyName")
private var _Waves: ImageVector? = null
