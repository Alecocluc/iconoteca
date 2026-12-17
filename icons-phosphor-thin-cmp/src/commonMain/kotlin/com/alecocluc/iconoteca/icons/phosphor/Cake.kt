package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Cake: ImageVector
    get() {
        if (_Cake != null) {
            return _Cake!!
        }
        _Cake = ImageVector.Builder(
            name = "Cake",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 112f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(132f)
                verticalLineTo(75.71f)
                arcTo(28f, 28f, 0f, false, false, 156f, 48f)
                curveToRelative(0f, -25.84f, -24.73f, -42.63f, -25.78f, -43.33f)
                arcToRelative(4f, 4f, 0f, false, false, -4.44f, 0f)
                curveTo(124.73f, 5.37f, 100f, 22.16f, 100f, 48f)
                arcToRelative(28f, 28f, 0f, false, false, 24f, 27.71f)
                verticalLineTo(92f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(23.33f)
                arcToRelative(36.85f, 36.85f, 0f, false, false, 8f, 22.91f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(158.24f)
                arcToRelative(36.85f, 36.85f, 0f, false, false, 8f, -22.91f)
                close()
                moveTo(108f, 48f)
                curveToRelative(0f, -17.39f, 14.37f, -30.53f, 20f, -35f)
                curveToRelative(5.63f, 4.48f, 20f, 17.62f, 20f, 35f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                close()
                moveToRelative(92f, 164f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(165.73f)
                arcTo(35.16f, 35.16f, 0f, false, false, 63f, 172f)
                arcToRelative(36.13f, 36.13f, 0f, false, false, 33f, -19.48f)
                arcToRelative(36f, 36f, 0f, false, false, 64f, 0f)
                arcTo(36.13f, 36.13f, 0f, false, false, 192f, 172f)
                horizontalLineToRelative(1f)
                arcToRelative(35.16f, 35.16f, 0f, false, false, 19f, -6.26f)
                verticalLineTo(200f)
                arcTo(12f, 12f, 0f, false, true, 200f, 212f)
                close()
                moveToRelative(20f, -76.67f)
                curveToRelative(0f, 15.39f, -12.21f, 28.25f, -27.21f, 28.66f)
                arcTo(28f, 28f, 0f, false, true, 164f, 136f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, -56f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, -28.79f, 28f)
                curveToRelative(-15f, -0.41f, -27.21f, -13.27f, -27.21f, -28.66f)
                verticalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
            }
        }.build()
        return _Cake!!
    }

@Suppress("ObjectPropertyName")
private var _Cake: ImageVector? = null
