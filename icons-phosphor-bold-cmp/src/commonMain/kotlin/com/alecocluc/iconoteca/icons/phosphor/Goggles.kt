package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Goggles: ImageVector
    get() {
        if (_Goggles != null) {
            return _Goggles!!
        }
        _Goggles = ImageVector.Builder(
            name = "Goggles",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 60f)
                horizontalLineTo(76f)
                arcTo(76.08f, 76.08f, 0f, false, false, 0f, 136f)
                verticalLineToRelative(4f)
                arcToRelative(24f, 24f, 0f, false, false, 13.74f, 21.69f)
                curveToRelative(3.15f, 8.71f, 10.51f, 16.75f, 21.52f, 23.27f)
                curveToRelative(11.52f, 6.81f, 25.6f, 11f, 36.74f, 11f)
                arcToRelative(44.06f, 44.06f, 0f, false, false, 42.32f, -32f)
                horizontalLineToRelative(27.36f)
                arcTo(44.06f, 44.06f, 0f, false, false, 184f, 196f)
                curveToRelative(18.53f, 0f, 50.62f, -12.81f, 58.31f, -34.33f)
                arcTo(24f, 24f, 0f, false, false, 256f, 140f)
                verticalLineToRelative(-4f)
                arcTo(76.08f, 76.08f, 0f, false, false, 180f, 60f)
                close()
                moveTo(76f, 84f)
                horizontalLineTo(180f)
                arcToRelative(52.07f, 52.07f, 0f, false, true, 51.13f, 42.6f)
                arcTo(65f, 65f, 0f, false, false, 220.74f, 119f)
                curveToRelative(-11.52f, -6.81f, -25.6f, -11f, -36.74f, -11f)
                arcToRelative(44.06f, 44.06f, 0f, false, false, -42.32f, 32f)
                horizontalLineTo(114.32f)
                arcTo(44.06f, 44.06f, 0f, false, false, 72f, 108f)
                curveToRelative(-13.4f, 0f, -33.9f, 6.71f, -47.13f, 18.56f)
                arcTo(52.08f, 52.08f, 0f, false, true, 76f, 84f)
                close()
                moveToRelative(-4f, 88f)
                curveToRelative(-14.13f, 0f, -36f, -12.15f, -36f, -20f)
                curveToRelative(0f, -2.74f, 3.55f, -7.61f, 11.48f, -12.3f)
                curveToRelative(9f, -5.32f, 18.8f, -7.7f, 24.52f, -7.7f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                close()
                moveToRelative(136.52f, -7.7f)
                curveToRelative(-9f, 5.32f, -18.8f, 7.7f, -24.52f, 7.7f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                curveToRelative(14.13f, 0f, 36f, 12.15f, 36f, 20f)
                curveTo(220f, 154.74f, 216.45f, 159.61f, 208.52f, 164.3f)
                close()
            }
        }.build()
        return _Goggles!!
    }

@Suppress("ObjectPropertyName")
private var _Goggles: ImageVector? = null
