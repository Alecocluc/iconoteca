package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SoccerBall: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(40.87f, 147.42f)
                lineToRelative(-11.69f, -16.09f)
                lineToRelative(13.95f, -40.64f)
                lineToRelative(18.93f, -6.15f)
                lineToRelative(29.65f, 22.74f)
                arcToRelative(91.32f, 91.32f, 0f, false, true, -12.9f, 40.14f)
                close()
                moveToRelative(-81.74f, 0f)
                horizontalLineTo(49.19f)
                arcToRelative(91.32f, 91.32f, 0f, false, true, -12.9f, -40.14f)
                lineToRelative(29.65f, -22.74f)
                lineToRelative(18.93f, 6.15f)
                lineToRelative(13.95f, 40.64f)
                close()
                moveTo(51.69f, 76.66f)
                lineToRelative(8.87f, 29.92f)
                lineTo(36f, 125.39f)
                arcTo(91.41f, 91.41f, 0f, false, true, 51.69f, 76.66f)
                close()
                moveTo(106.13f, 156f)
                lineTo(92.77f, 117.08f)
                lineTo(128f, 92.85f)
                lineToRelative(35.23f, 24.23f)
                lineTo(149.87f, 156f)
                close()
                moveToRelative(89.31f, -49.42f)
                lineToRelative(8.87f, -29.92f)
                arcTo(91.41f, 91.41f, 0f, false, true, 220f, 125.39f)
                close()
                moveToRelative(2.87f, -37.84f)
                lineToRelative(-10.72f, 36.19f)
                lineToRelative(-19f, 6.16f)
                lineTo(132f, 85.9f)
                verticalLineTo(66.1f)
                lineToRelative(32.68f, -22.46f)
                arcTo(92.44f, 92.44f, 0f, false, true, 198.31f, 68.74f)
                close()
                moveTo(155.54f, 40.21f)
                lineTo(128f, 59.15f)
                lineTo(100.46f, 40.21f)
                arcToRelative(92.18f, 92.18f, 0f, false, true, 55.08f, 0f)
                close()
                moveTo(91.32f, 43.64f)
                lineTo(124f, 66.1f)
                verticalLineTo(85.9f)
                lineTo(87.36f, 111.09f)
                lineToRelative(-19f, -6.16f)
                lineTo(57.69f, 68.74f)
                arcTo(92.44f, 92.44f, 0f, false, true, 91.32f, 43.64f)
                close()
                moveTo(54.61f, 183.42f)
                horizontalLineTo(86.34f)
                lineToRelative(11.1f, 31.36f)
                arcTo(92.46f, 92.46f, 0f, false, true, 54.61f, 183.42f)
                close()
                moveToRelative(52.3f, 34.14f)
                lineToRelative(-13.27f, -37.5f)
                lineTo(105.32f, 164f)
                horizontalLineToRelative(45.36f)
                lineToRelative(11.68f, 16.06f)
                lineToRelative(-13.27f, 37.5f)
                arcToRelative(92.37f, 92.37f, 0f, false, true, -42.18f, 0f)
                close()
                moveToRelative(51.65f, -2.78f)
                lineToRelative(11.1f, -31.36f)
                horizontalLineToRelative(31.73f)
                arcTo(92.46f, 92.46f, 0f, false, true, 158.56f, 214.78f)
                close()
            }
        }.build()
        return _SoccerBall!!
    }

@Suppress("ObjectPropertyName")
private var _SoccerBall: ImageVector? = null
