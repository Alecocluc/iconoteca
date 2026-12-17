package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Parachute: ImageVector
    get() {
        if (_Parachute != null) {
            return _Parachute!!
        }
        _Parachute = ImageVector.Builder(
            name = "Parachute",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 120f)
                arcToRelative(100f, 100f, 0f, false, false, -200f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 1.3f, 2.94f)
                arcToRelative(2.81f, 2.81f, 0f, false, false, 0.3f, 0.26f)
                lineTo(124f, 194f)
                verticalLineToRelative(26f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(194f)
                lineToRelative(94.4f, -70.8f)
                horizontalLineToRelative(0f)
                arcTo(4f, 4f, 0f, false, false, 228f, 120f)
                close()
                moveToRelative(-8.09f, -4f)
                horizontalLineTo(172f)
                curveTo(171f, 67.38f, 152.13f, 40.86f, 140f, 28.79f)
                arcTo(92.14f, 92.14f, 0f, false, true, 219.91f, 116f)
                close()
                moveTo(128f, 28.89f)
                arcTo(76.67f, 76.67f, 0f, false, true, 145f, 47.64f)
                curveToRelative(8.36f, 12.69f, 18.27f, 34.71f, 19f, 68.36f)
                horizontalLineTo(92.05f)
                curveToRelative(0.73f, -33.65f, 10.64f, -55.67f, 19f, -68.36f)
                arcTo(76.47f, 76.47f, 0f, false, true, 128f, 28.89f)
                close()
                moveTo(161.2f, 124f)
                lineTo(128f, 183.76f)
                lineTo(94.8f, 124f)
                close()
                moveToRelative(-75.55f, 0f)
                lineToRelative(29.74f, 53.54f)
                lineTo(44f, 124f)
                close()
                moveToRelative(84.7f, 0f)
                horizontalLineTo(212f)
                lineToRelative(-71.39f, 53.54f)
                close()
                moveTo(116f, 28.79f)
                curveTo(103.87f, 40.86f, 85f, 67.38f, 84f, 116f)
                horizontalLineTo(36.09f)
                arcTo(92.14f, 92.14f, 0f, false, true, 116f, 28.79f)
                close()
            }
        }.build()
        return _Parachute!!
    }

@Suppress("ObjectPropertyName")
private var _Parachute: ImageVector? = null
