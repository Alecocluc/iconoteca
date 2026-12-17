package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SoccerBall: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(77.67f, 147.42f)
                horizontalLineTo(169.89f)
                lineTo(159.41f, 159f)
                lineToRelative(13.29f, -38.72f)
                lineToRelative(17f, -5.51f)
                lineToRelative(27.94f, 21.43f)
                arcTo(89.38f, 89.38f, 0f, false, true, 205.67f, 173.42f)
                close()
                moveToRelative(-119.56f, 0f)
                horizontalLineTo(50.33f)
                arcTo(89.38f, 89.38f, 0f, false, true, 38.38f, 136.2f)
                lineToRelative(27.94f, -21.43f)
                lineToRelative(17f, 5.51f)
                lineTo(96.59f, 159f)
                close()
                moveTo(51f, 81.42f)
                lineToRelative(7.24f, 24.41f)
                lineToRelative(-20f, 15.34f)
                arcTo(89.47f, 89.47f, 0f, false, true, 51f, 81.42f)
                close()
                moveTo(107.56f, 154f)
                lineTo(95.15f, 117.86f)
                lineTo(128f, 95.28f)
                lineToRelative(32.85f, 22.58f)
                lineTo(148.44f, 154f)
                close()
                moveToRelative(90.19f, -48.17f)
                lineTo(205f, 81.42f)
                arcToRelative(89.47f, 89.47f, 0f, false, true, 12.75f, 39.75f)
                close()
                moveToRelative(-1.66f, -36.62f)
                lineTo(186f, 103.35f)
                lineToRelative(-17f, 5.53f)
                lineToRelative(-35f, -24f)
                verticalLineTo(67.16f)
                lineToRelative(30.9f, -21.24f)
                arcTo(90.3f, 90.3f, 0f, false, true, 196.09f, 69.21f)
                close()
                moveTo(150.92f, 41f)
                lineTo(128f, 56.72f)
                lineTo(105.08f, 41f)
                arcToRelative(90.22f, 90.22f, 0f, false, true, 45.84f, 0f)
                close()
                moveTo(91.11f, 45.91f)
                lineTo(122f, 67.16f)
                verticalLineTo(84.84f)
                lineToRelative(-35f, 24f)
                lineToRelative(-17f, -5.53f)
                lineTo(59.91f, 69.21f)
                arcTo(90.4f, 90.4f, 0f, false, true, 91.11f, 45.91f)
                close()
                moveTo(58.75f, 185.42f)
                horizontalLineTo(84.93f)
                lineToRelative(9.19f, 26f)
                arcTo(90.37f, 90.37f, 0f, false, true, 58.75f, 185.42f)
                close()
                moveToRelative(49.68f, 30.43f)
                lineTo(95.88f, 180.39f)
                lineTo(106.34f, 166f)
                horizontalLineToRelative(43.32f)
                lineToRelative(10.46f, 14.39f)
                lineToRelative(-12.55f, 35.46f)
                arcToRelative(90.14f, 90.14f, 0f, false, true, -39.14f, 0f)
                close()
                moveToRelative(53.45f, -4.48f)
                lineToRelative(9.19f, -26f)
                horizontalLineToRelative(26.18f)
                arcTo(90.37f, 90.37f, 0f, false, true, 161.88f, 211.37f)
                close()
            }
        }.build()
        return _SoccerBall!!
    }

@Suppress("ObjectPropertyName")
private var _SoccerBall: ImageVector? = null
