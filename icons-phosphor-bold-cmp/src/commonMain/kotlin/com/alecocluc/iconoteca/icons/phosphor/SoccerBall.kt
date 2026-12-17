package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SoccerBall: ImageVector
    get() {
        if (_SoccerBall != null) {
            return _SoccerBall!!
        }
        _SoccerBall = ImageVector.Builder(
            name = "SoccerBall",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(76f, 72.25f)
                lineTo(182f, 99.4f)
                lineTo(140f, 69.78f)
                verticalLineTo(44.87f)
                arcTo(84.23f, 84.23f, 0f, false, true, 204f, 92.25f)
                close()
                moveTo(104.5f, 160f)
                lineTo(90.21f, 117.33f)
                lineTo(128f, 90.68f)
                lineToRelative(37.79f, 26.65f)
                lineTo(151.5f, 160f)
                close()
                moveTo(116f, 44.87f)
                verticalLineTo(69.78f)
                lineTo(74f, 99.4f)
                lineTo(52f, 92.25f)
                arcTo(84.23f, 84.23f, 0f, false, true, 116f, 44.87f)
                close()
                moveTo(44f, 128f)
                arcToRelative(84.26f, 84.26f, 0f, false, true, 1f, -12.79f)
                lineToRelative(21.57f, 7f)
                lineToRelative(16f, 47.74f)
                lineTo(69.36f, 188.06f)
                arcTo(83.72f, 83.72f, 0f, false, true, 44f, 128f)
                close()
                moveToRelative(44.73f, 74.23f)
                lineTo(102f, 184f)
                horizontalLineToRelative(52f)
                lineToRelative(13.25f, 18.23f)
                arcToRelative(83.81f, 83.81f, 0f, false, true, -78.54f, 0f)
                close()
                moveToRelative(97.91f, -14.17f)
                lineTo(173.48f, 170f)
                lineToRelative(16f, -47.74f)
                lineToRelative(21.57f, -7f)
                arcToRelative(84f, 84f, 0f, false, true, -24.39f, 72.85f)
                close()
            }
        }.build()
        return _SoccerBall!!
    }

@Suppress("ObjectPropertyName")
private var _SoccerBall: ImageVector? = null
